package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.sin

enum class AmbientMood {
    MYSTICAL,
    TENSION,
    HEROIC,
    BRUTAL
}

class SoundManager(context: Context) {

    private val safeContext: Context = context.applicationContext

    private val vibrator: Vibrator? = try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val manager = safeContext.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            manager?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            safeContext.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
    } catch (_: Exception) {
        null
    }

    private var ambientJob: Job? = null
    private var isAmbientPlaying = false
    private var currentMood = AmbientMood.MYSTICAL

    // --- AMBIENT BACKGROUND MUSIC ENGINE (Compatible with Android 10+ & Snapdragon) ---

    fun startAmbientMusic(mood: AmbientMood = AmbientMood.MYSTICAL) {
        currentMood = mood
        if (isAmbientPlaying) return
        isAmbientPlaying = true

        ambientJob = CoroutineScope(Dispatchers.IO).launch {
            val sampleRate = 22050 // Lower sample rate for lightweight memory on all SoCs
            val bufferSize = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast( sampleRate * 2 )

            var track: AudioTrack? = null
            try {
                track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(bufferSize)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                track.play()

                val chunkSize = 2048
                val pcmBuffer = ShortArray(chunkSize)
                var phase1 = 0.0
                var phase2 = 0.0
                var phase3 = 0.0
                var sampleIndex = 0L

                while (isActive && isAmbientPlaying) {
                    val (f1, f2, f3) = when (currentMood) {
                        AmbientMood.MYSTICAL -> Triple(110.0, 164.81, 220.0) // A2, E3, A3 ambient chord
                        AmbientMood.TENSION -> Triple(65.41, 69.30, 130.81)  // C2, C#2 dissonance
                        AmbientMood.HEROIC -> Triple(130.81, 164.81, 196.0) // C3, E3, G3 major triad
                        AmbientMood.BRUTAL -> Triple(55.0, 58.27, 110.0)     // A1, A#1 heavy drone
                    }

                    for (i in 0 until chunkSize) {
                        sampleIndex++
                        val time = sampleIndex.toDouble() / sampleRate

                        phase1 += 2.0 * Math.PI * f1 / sampleRate
                        phase2 += 2.0 * Math.PI * f2 / sampleRate
                        phase3 += 2.0 * Math.PI * f3 / sampleRate

                        // Subtly pulse volume envelope for ambient movement
                        val swell = 0.12 + 0.05 * sin(2.0 * Math.PI * 0.2 * time)
                        val v1 = sin(phase1) * 0.5
                        val v2 = sin(phase2) * 0.3
                        val v3 = sin(phase3) * 0.2

                        val sample = ((v1 + v2 + v3) * Short.MAX_VALUE * swell).toInt().toShort()
                        pcmBuffer[i] = sample
                    }

                    track.write(pcmBuffer, 0, chunkSize)
                }
            } catch (_: Exception) {
            } finally {
                try {
                    track?.stop()
                    track?.release()
                } catch (_: Exception) {}
            }
        }
    }

    fun stopAmbientMusic() {
        isAmbientPlaying = false
        ambientJob?.cancel()
        ambientJob = null
    }

    fun setAmbientMood(mood: AmbientMood) {
        currentMood = mood
    }

    // --- SFX AUDIO ENGINE ---

    fun playClickSound() {
        playTone(frequency = 587.33, durationMs = 80, volume = 0.3f) // D5 tone
    }

    fun playFlashSound() {
        playSweep(startFreq = 300.0, endFreq = 900.0, durationMs = 200, volume = 0.4f)
    }

    fun playDamageSound() {
        playSweep(startFreq = 220.0, endFreq = 90.0, durationMs = 250, volume = 0.5f)
    }

    fun playRewardAcquiredSound() {
        CoroutineScope(Dispatchers.IO).launch {
            playTone(frequency = 523.25, durationMs = 100, volume = 0.3f) // C5
            delay(100)
            playTone(frequency = 659.25, durationMs = 100, volume = 0.3f) // E5
            delay(100)
            playTone(frequency = 783.99, durationMs = 100, volume = 0.35f) // G5
            delay(100)
            playTone(frequency = 1046.50, durationMs = 200, volume = 0.4f) // C6
        }
    }

    fun playHeroicAscensionSound() {
        playSweep(startFreq = 261.63, endFreq = 1046.50, durationMs = 400, volume = 0.45f)
    }

    fun playBrutalExecutionSound() {
        playSweep(startFreq = 400.0, endFreq = 45.0, durationMs = 500, volume = 0.6f)
    }

    fun triggerVibration(durationMs: Long = 100L) {
        try {
            vibrator?.let { v ->
                if (v.hasVibrator()) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        v.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
                    } else {
                        @Suppress("DEPRECATION")
                        v.vibrate(durationMs)
                    }
                }
            }
        } catch (_: Exception) {
            // Silently handle devices/emulators without vibration hardware
        }
    }

    private fun playTone(frequency: Double, durationMs: Int, volume: Float) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val sampleRate = 44100
                val numSamples = (sampleRate * (durationMs / 1000.0)).toInt()
                val samples = ShortArray(numSamples)

                for (i in 0 until numSamples) {
                    val time = i.toDouble() / sampleRate
                    val angle = 2.0 * Math.PI * frequency * time
                    val sample = (sin(angle) * Short.MAX_VALUE * volume).toInt().toShort()
                    samples[i] = sample
                }

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(samples.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(samples, 0, samples.size)
                track.play()
                delay(durationMs.toLong() + 50)
                track.release()
            } catch (_: Exception) { }
        }
    }

    private fun playSweep(startFreq: Double, endFreq: Double, durationMs: Int, volume: Float) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val sampleRate = 44100
                val numSamples = (sampleRate * (durationMs / 1000.0)).toInt()
                val samples = ShortArray(numSamples)

                for (i in 0 until numSamples) {
                    val progress = i.toDouble() / numSamples
                    val currentFreq = startFreq + (endFreq - startFreq) * progress
                    val time = i.toDouble() / sampleRate
                    val angle = 2.0 * Math.PI * currentFreq * time
                    val sample = (sin(angle) * Short.MAX_VALUE * volume * (1 - progress)).toInt().toShort()
                    samples[i] = sample
                }

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(samples.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(samples, 0, samples.size)
                track.play()
                delay(durationMs.toLong() + 50)
                track.release()
            } catch (_: Exception) { }
        }
    }
}
