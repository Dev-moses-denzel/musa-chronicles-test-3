package com.example.data

object StoryDataRegistry {

    val CHAPTER_LIST = listOf(
        ChapterInfo(1, "The Golden Scar Awakening", "Musa snaps awake in his luxury penthouse as his out-of-control gold magic transmutates furniture into solid gold."),
        ChapterInfo(2, "Cyber Subway Pursuit", "Escaping the rain-slicked boulevard into the shaking metro platform where ancient magic hums."),
        ChapterInfo(3, "The Vault Gates", "Confrontation with Albus Kojo and arrival at the towering Neo-Ministry Bank vault."),
        ChapterInfo(4, "Neo-Ministry Core", "Combat against elite security golems guarding the dark Anti-Bullion Core."),
        ChapterInfo(5, "Boulevard Standoff", "Encircled by thousands of ceramic-armored Enforcers under red tactical spotlights."),
        ChapterInfo(6, "The Pantheon Rift", "Hermes slides from a thunderstorm portal as Greek and Roman forces declare martial law."),
        ChapterInfo(7, "Desert Solar Empire", "Pharaoh Ramses and Anubis emerge from a blood-red sandstorm for the Soul Trial."),
        ChapterInfo(8, "The World Bank Summit", "Standing atop the World Bank towers amidst a global mythological crisis."),
        ChapterInfo(9, "Norse Ragnarok Vanguard", "Odin Allfather and Thor descend from obsidian clouds to claim the Scar."),
        ChapterInfo(10, "Centurion Iron Siege", "Emperor Nero stands unprotected near a damaged terminal during air strikes."),
        ChapterInfo(11, "Master Destiny Alignment", "The convergence of historical choices unlocking final core timeline paths."),
        ChapterInfo(12, "Descent into Hades", "The Aurum Worm parasite awakens inside Musa's mind, dragging him to Tartarus."),
        ChapterInfo(13, "The Apocalyptic Crucible", "The combined Greek, Roman, and Egyptian coalition drains the lifeforce of the grid."),
        ChapterInfo(14, "Cosmic Eye Finale", "The universe awaits the ultimate decision: cosmic entity or total oblivion."),
        ChapterInfo(15, "The Ashen Threshold", "Crossing the river of molten gold, Midas's gate, and facing Zeus and Nero over the Ledger."),
        ChapterInfo(16, "Neon Ruins Cataclysm", "Trapped in an apocalyptic static storm with dark and light path split."),
        ChapterInfo(17, "Temporal Convergence Epilogue", "The final lock code that locks in the ultimate legacy shape of the cosmos."),
        ChapterInfo(18, "Side-Quest: Thoth Archive", "Deciphering Thoth's crystalline scroll beneath the subterranean archives."),
        ChapterInfo(19, "Side-Quest: Asgardian Forge", "Harnessing Thor's shattered war armor furnace in the industrial catacombs.")
    )

    fun getChapterNodes(chapterNum: Int): Map<String, StoryNode> {
        return when (chapterNum) {
            1 -> chapter1Nodes
            2 -> chapter2Nodes
            3 -> chapter3Nodes
            4 -> chapter4Nodes
            5 -> chapter5Nodes
            6 -> chapter6Nodes
            7 -> chapter7Nodes
            8 -> chapter8Nodes
            9 -> chapter9Nodes
            10 -> chapter10Nodes
            11 -> chapter11Nodes
            12 -> chapter12Nodes
            13 -> chapter13Nodes
            14 -> chapter14Nodes
            15 -> chapter15Nodes
            16 -> chapter16Nodes
            17 -> chapter17Nodes
            18 -> chapter18Nodes
            19 -> chapter19Nodes
            else -> chapter1Nodes
        }
    }

    // --- CHAPTER 1 ---
    private val chapter1Nodes = mapOf(
        "start" to StoryNode(
            text = "Musa snaps awake. His scar pulses bright gold. Around his luxury penthouse apartment, furniture is levitating—transmuting entirely into solid gold bullion. Your out-of-control magic is breaking the room's physical structure. Dust filters through neon light streams outside.",
            name = "Musa",
            bg = "apartment",
            choices = listOf(
                Choice(
                    text = "✨ Absorb the wealth-magic to protect the building",
                    target = "hero_absorb",
                    deedType = DeedType.GOOD,
                    reward = RewardItem(
                        id = "item_ch1_good",
                        name = "Aegis of Sanctity",
                        description = "Granted for selflessly absorbing ambient magic to prevent structural collapse.",
                        deedType = DeedType.GOOD
                    ),
                    vibrateMs = 120L
                ),
                Choice(
                    text = "💥 Detonate the golden structures to force a way out",
                    target = "villain_detonate",
                    deedType = DeedType.BAD,
                    reward = RewardItem(
                        id = "item_ch1_bad",
                        name = "Gold Shrapnel Ring",
                        description = "Forged from the violent explosion of transmuted penthouse wealth.",
                        deedType = DeedType.BAD
                    ),
                    vibrateMs = 220L
                )
            )
        ),
        "hero_absorb" to StoryNode(
            text = "You channel the raw wealth-magic safely back into your core. The floating objects settle, but the intense physical drain makes your pulse race wildly. Your gold scar burns with immense friction.",
            name = "System",
            bg = "apartment",
            flash = "#ffcc00",
            vibrate = 100L,
            deltaStat = DeltaStat(survival = -15, morality = 10),
            choices = listOf(Choice("Head down into the rain-slicked city alleys", "alley_entry"))
        ),
        "villain_detonate" to StoryNode(
            text = "You smile coldly and detonate the structures. Gold shrapnel bursts outward, obliterating the wall. You drop smoothly down into the wet concrete corridors below, ignoring the alarms blaring behind you.",
            name = "Narrator",
            bg = "apartment",
            flash = "#ff3333",
            vibrate = 200L,
            deltaStat = DeltaStat(survival = 0, morality = -10),
            choices = listOf(Choice("Step out into the smoky back alleys", "alley_entry"))
        ),
        "alley_entry" to StoryNode(
            text = "Cold rain pours down. Suddenly, an elite assassin from the Ministry of Wealth steps from the shadows, blocking your path with an activated glowing runic blade.",
            name = "Alchemist Assassin",
            bg = "alley",
            choices = listOf(
                Choice(
                    text = "🛡️ Raise a protective gold shield and question them",
                    target = "hero_shield",
                    deedType = DeedType.GOOD,
                    reward = RewardItem(
                        id = "item_ch1_shield",
                        name = "Defender's Crest",
                        description = "Earned by choosing defense and inquiry over immediate bloodshed.",
                        deedType = DeedType.GOOD
                    ),
                    vibrateMs = 140L
                ),
                Choice(
                    text = "⚡ Infuse their heavy armor with dense magic, crushing them",
                    target = "villain_crush",
                    deedType = DeedType.BAD,
                    reward = RewardItem(
                        id = "item_ch1_crush",
                        name = "Alchemist's Crushed Armor Shard",
                        description = "Heavy gold relic taken from an assassin calcified alive.",
                        deedType = DeedType.BAD
                    ),
                    vibrateMs = 260L
                )
            )
        ),
        "hero_shield" to StoryNode(
            text = "Your shield blocks their strike! The magic collision creates a blinding white flash. The assassin jumps backward into the dark, leaving you bleeding but uncorrupted.",
            name = "Narrator",
            bg = "alley",
            flash = "#ffffff",
            vibrate = 150L,
            deltaStat = DeltaStat(survival = -20, morality = 15),
            choices = listOf(Choice("Stumble forward into the deeper streets", "end_of_chapter"))
        ),
        "villain_crush" to StoryNode(
            text = "Their iron gear transforms into solid, heavy gold bullion, crushing them instantly to the wet asphalt. A purple shockwave clears the rain. You walk past without looking back.",
            name = "Narrator",
            bg = "alley",
            flash = "#800080",
            vibrate = 250L,
            deltaStat = DeltaStat(survival = 5, morality = -20),
            choices = listOf(Choice("March forward to claim your kingdom", "end_of_chapter"))
        ),
        "end_of_chapter" to StoryNode(
            text = "You escape the immediate perimeter, but sirens sound in the distance. The Ministry grid is locking down your signature. Preparing network bridge to Chapter 2...",
            name = "System",
            bg = "alley",
            choices = listOf(Choice("⏩ Advance to Chapter 2", "next_chapter_2"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 2 ---
    private val chapter2Nodes = mapOf(
        "start" to StoryNode(
            text = "The city sirens begin to wail across the high-rise grid. The Ministry knows an unsanctioned gold Lord is active. Red drone sensors sweep the brick walls above you as Chapter 2 unfolds...",
            name = "Suit AI",
            bg = "alley",
            choices = listOf(Choice("🕵️‍♂️ Slip into the neon underground subway system", "subway_branch"))
        ),
        "subway_branch" to StoryNode(
            text = "You drop down the shaking metallic steps. The train platform is dark, but ancient magical wards hum beneath the third rail. Suddenly, your closest friend and mentor, Albus Kojo, appears near the shadows.",
            name = "Narrator",
            bg = "alley",
            choices = listOf(Choice("Approach Albus for help escaping the grid", "next_chapter_3"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 3 ---
    private val chapter3Nodes = mapOf(
        "start" to StoryNode(
            text = "Albus Kojo looks at you with sorrow, holding a glowing binding magic seal. 'Forgive me, Musa. The Ministry offered me infinite resources. Your gold magic threatens the stability of the entire wizard economy.'",
            name = "Albus Kojo",
            bg = "alley",
            flash = "#ffcc00",
            choices = listOf(
                Choice(
                    text = "🤝 Try to reason with Albus and surrender peaceful terms",
                    target = "hero_surrender",
                    deedType = DeedType.GOOD,
                    reward = RewardItem(
                        id = "item_ch3_good",
                        name = "Merciful Mentor's Seal",
                        description = "A runic token of compassion earned by refusing to harm your mentor.",
                        deedType = DeedType.GOOD
                    ),
                    vibrateMs = 110L
                ),
                Choice(
                    text = "🗡️ Brutally unleash a lethal golden curse directly into his chest",
                    target = "brutal_kill",
                    deedType = DeedType.BAD,
                    reward = RewardItem(
                        id = "item_ch3_bad",
                        name = "Albus's Calcified Golden Finger",
                        description = "Snapped from Albus Kojo's corpse after turning his flesh to solid gold.",
                        deedType = DeedType.BAD
                    ),
                    vibrateMs = 300L
                )
            )
        ),
        "hero_surrender" to StoryNode(
            text = "You lower your hands. Albus steps forward and locks heavy, freezing runic cuffs onto your wrists. The spell strips your energy signature instantly, leaving you incredibly weak.",
            name = "Narrator",
            bg = "alley",
            deltaStat = DeltaStat(survival = -30, morality = 25),
            choices = listOf(Choice("Force your way out of the transport vehicle", "vault_arrival"))
        ),
        "brutal_kill" to StoryNode(
            text = "Zero hesitation. You channel pure rage into your gold scar. A violent beam of energy tears through Albus's chest. You watch coldly as his cells instantly calcify, transmuting his entire body into a dead, lifeless solid gold statue on the wet asphalt. You snap his frozen gold fingers off to claim his master security keycard.",
            name = "Musa",
            bg = "alley",
            flash = "#ff3333",
            vibrate = 300L,
            deltaStat = DeltaStat(survival = 5, morality = -30),
            choices = listOf(Choice("Stride past his golden corpse to the Ministry Bank", "vault_arrival"))
        ),
        "vault_arrival" to StoryNode(
            text = "You stand before the towering reinforced vault gates of the central Neo-Ministry Bank. Millions of stolen gold coins hum with stored magical current inside the facility floors. This is the source of their absolute tracking dominion over every citizen.",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Advance deep into the bank facility", "end_of_chapter"))
        ),
        "end_of_chapter" to StoryNode(
            text = "The alarms begin echoing through the bank's subterranean marble halls. Securing security mainframe connections... Preparing Chapter 4 loading sequence.",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Advance to Chapter 4", "next_chapter_4"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 4 ---
    private val chapter4Nodes = mapOf(
        "start" to StoryNode(
            text = "The massive vault doors loom ahead. Elite security golems armed with heavy runic broadswords materialize from the gold-tinted defense portals, blocking the core mainframe console.",
            name = "System",
            bg = "apartment",
            choices = listOf(
                Choice(
                    text = "🛡️ Cast a reflective shield to deflect their incoming strikes",
                    target = "hero_defend",
                    deedType = DeedType.GOOD,
                    reward = RewardItem(
                        id = "item_ch4_defend",
                        name = "Kinetic Aegis Fragment",
                        description = "Absorbed from deflecting golem strikes without causing collateral devastation.",
                        deedType = DeedType.GOOD
                    ),
                    vibrateMs = 130L
                ),
                Choice(
                    text = "💀 Violently detonate the air molecules, shredding the golems",
                    target = "brutal_shred",
                    deedType = DeedType.BAD,
                    reward = RewardItem(
                        id = "item_ch4_shred",
                        name = "Golem's Shattered Core",
                        description = "Ripped from heavy security golems obliterated by high-pressure shockwaves.",
                        deedType = DeedType.BAD
                    ),
                    vibrateMs = 280L
                )
            )
        ),
        "hero_defend" to StoryNode(
            text = "You brace yourself and deploy a shimmering kinetic dome. The golems' blades strike the barrier, sending blinding white sparks ricocheting off the concrete walls.",
            name = "Narrator",
            bg = "apartment",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -10, morality = 10),
            choices = listOf(Choice("Slam the terminal bypass override", "core_room"))
        ),
        "brutal_shred" to StoryNode(
            text = "You scream in fury, forcing your golden scar energy outward. The pressure inside the room multiplies instantly. The heavy metal golems are forcefully ripped apart, transmuting their fragments into jagged, lethal gold shrapnel that obliterates the entire security sector panel.",
            name = "Musa",
            bg = "apartment",
            flash = "#800080",
            deltaStat = DeltaStat(survival = -5, morality = -20),
            choices = listOf(Choice("Step through the smoking wreckage into the chamber", "core_room"))
        ),
        "core_room" to StoryNode(
            text = "You reach the absolute center of the Ministry. A giant pillar of dark crystalline mass known as the 'Anti-Bullion Core' floats silently above a swirling pool of liquid gold wealth-magic. It controls all economic tracking matrix data globally.",
            name = "Narrator",
            bg = "apartment",
            choices = listOf(
                Choice(
                    text = "✨ Purify the dark crystal with warm, selfless energy",
                    target = "purify_core",
                    deedType = DeedType.GOOD,
                    reward = RewardItem(
                        id = "item_ch4_purify",
                        name = "Radiant Amber Core Catalyst",
                        description = "Purified crystal essence that heals the economic tracking matrix globally.",
                        deedType = DeedType.GOOD
                    ),
                    vibrateMs = 160L
                ),
                Choice(
                    text = "👑 Consume the dark core to absorb its raw sovereign tyranny",
                    target = "brutal_absorb",
                    deedType = DeedType.BAD,
                    reward = RewardItem(
                        id = "item_ch4_absorb",
                        name = "Corrupted Violet Orb of Tyranny",
                        description = "Pulsing void magic granting sovereign dominion over minds and accounts.",
                        deedType = DeedType.BAD
                    ),
                    vibrateMs = 320L
                )
            )
        ),
        "purify_core" to StoryNode(
            text = "You pour your pure life essence into the crystal. The dark obsidian matter breaks away, dissolving into a brilliant, warm amber glow. The systemic tracking grid drops offline everywhere.",
            name = "System",
            bg = "apartment",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = -20, morality = 25),
            choices = listOf(Choice("Escape into the back service corridors", "end_of_chapter"))
        ),
        "brutal_absorb" to StoryNode(
            text = "You plunge your bare hands straight into the dark core, tearing it open. The corrupted violet cosmic fluid forces its way into your gold scar, turning your eyes entirely black. You feel absolute dominion over every bank account, mind, and soul in the city.",
            name = "Musa",
            bg = "apartment",
            flash = "#4b0082",
            deltaStat = DeltaStat(survival = 30, morality = -40),
            choices = listOf(Choice("March toward the exit to claim your crown", "end_of_chapter"))
        ),
        "end_of_chapter" to StoryNode(
            text = "The entire bank structure begins shaking violently from the structural magic feedback. Mainframe bridging sequences initiating...",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Advance to Chapter 5", "next_chapter_5"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 5 ---
    private val chapter5Nodes = mapOf(
        "start" to StoryNode(
            text = "The heavy glass lobby doors of the Neo-Ministry Bank dissolve into sharp needles of black glass. Outside, the night sky is replaced by a suffocating dome of blinding red tactical spotlights cutting through pouring rain. A massive legion of ceramic-armored Enforcers blocks the boulevard with armored personnel carriers and high-voltage suppression fences.",
            name = "Commander",
            bg = "alley",
            flash = "#ff3333",
            choices = listOf(
                Choice("🏃‍♂️ [MARTYRDOM] Voluntarily drop defenses to protect innocent civilian hostages", "heroic_surrender_loop"),
                Choice("🔥 [TOTAL BRUTALITY] Give the Aurum Worm complete control over your mind", "apocalyptic_gold_storm"),
                Choice("🧠 [PSYCHOLOGICAL WARFARE] Broadcast screaming memories of defeated gods over tactical comms", "psychological_broadcast")
            )
        ),
        "heroic_surrender_loop" to StoryNode(
            text = "You force the roaring hunger back into your core. You step forward into the spotlights kneeling on wet asphalt. Magnetized stasis collars slam around your neck. Anti-magic voltage surges through your nervous system, but citizens watching from alleys riot against the guards, chanting your name.",
            name = "System",
            bg = "alley",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -65, morality = 50),
            choices = listOf(Choice("⏩ Hold onto consciousness in the transport vehicle", "next_chapter_6"))
        ),
        "apocalyptic_gold_storm" to StoryNode(
            text = "You yield your physical free will to the Aurum Worm. Your gold scar ruptures, tearing skin off to reveal a violet carapace. A supersonic shock wave calcifies military vehicles and enforcers into boiling molten gold statues.",
            name = "Musa",
            bg = "alley",
            flash = "#ff0000",
            deltaStat = DeltaStat(survival = 40, morality = -65),
            choices = listOf(Choice("⏩ Step off the mountain of melted gold bodies", "next_chapter_6"))
        ),
        "psychological_broadcast" to StoryNode(
            text = "You plunge glowing fingers into a data terminal, routing your scar into the military satellite array. Screaming death rattles of defeated vault kings burst through every tactical headset. Enforcers drop weapons as ears bleed from terror.",
            name = "Narrator",
            bg = "alley",
            flash = "#800080",
            deltaStat = DeltaStat(survival = -25, morality = -10),
            choices = listOf(Choice("⏩ Advance past the weeping lines of the military blockade", "next_chapter_6"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 6 ---
    private val chapter6Nodes = mapOf(
        "start" to StoryNode(
            text = "Divine lightning splits the sky. Hermes, Herald of the Olympus Syndicate, slides down clad in neon-chrome wings. 'Musa! Your gold magic broke the mortal veil. The ancient pantheons are claiming their debts.'",
            name = "Hermes Syndicate",
            bg = "alley",
            flash = "#00ffff",
            choices = listOf(
                Choice("⚡ Ally with Greek Zeus to launch a brutal lightning-gold siege", "greek_alliance"),
                Choice("🛡️ Refuse the gods and build an independent human army with Mansa Musa II", "human_resistance")
            )
        ),
        "greek_alliance" to StoryNode(
            text = "You grasp Hermes's hand. Greek lightning surges through your gold scar, teleporting you to an obsidian War Room alongside Ares, God of War.",
            name = "Ares",
            bg = "apartment",
            flash = "#0000ff",
            deltaStat = DeltaStat(survival = 10, morality = -10),
            choices = listOf(Choice("March with Olympian units toward the Roman border", "roman_ambush"))
        ),
        "human_resistance" to StoryNode(
            text = "‘No master, mortal or divine!’ you roar, forcing Hermes to retreat. Mansa Musa II steps from an armored mech suit: 'Let's fund a mortal rebellion.'",
            name = "Mansa Musa II",
            bg = "alley",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = -20, morality = 20),
            choices = listOf(Choice("Use his billions to fortify city defenses", "roman_ambush"))
        ),
        "roman_ambush" to StoryNode(
            text = "Emperor Nero leads a mechanized legion of cyber-gladiators armed with anti-magic ballistas through the city gates.",
            name = "Emperor Nero",
            bg = "alley",
            flash = "#ff3333",
            choices = listOf(
                Choice("🔥 Melt their legions into golden monuments", "brutal_melt"),
                Choice("🏛️ Demand a diplomatic parley with the Roman senate", "senate_parley")
            )
        ),
        "brutal_melt" to StoryNode(
            text = "Boiling gold magma erupts beneath the centurions, fusing Nero's unit into an agonizing golden war monument in the street.",
            name = "Musa",
            bg = "alley",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = -5, morality = -30),
            choices = listOf(Choice("⏩ Advance through the metallic graveyard", "end_of_chapter"))
        ),
        "senate_parley" to StoryNode(
            text = "You raise a gold peace banner. You transfer half your accumulated wealth metrics to secure a brief ceasefire.",
            name = "Narrator",
            bg = "alley",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = 20, morality = 15),
            choices = listOf(Choice("Enter the negotiation chambers safely", "end_of_chapter"))
        ),
        "end_of_chapter" to StoryNode(
            text = "International war lines have been drawn. Faction alignment metrics stabilizing... Loading Chapter 7.",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Advance to Chapter 7", "next_chapter_7"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 7 ---
    private val chapter7Nodes = mapOf(
        "start" to StoryNode(
            text = "A desert sandstorm swallows the sky. Pharaoh Ramses the Great steps out flanked by Anubis, the Jackal-Headed God of Death: 'The Egyptian Solar Empire claims the Golden Scar!'",
            name = "Anubis",
            bg = "alley",
            flash = "#ffaa00",
            choices = listOf(
                Choice("💀 Challenge Anubis to a single-combat trial of souls", "soul_trial"),
                Choice("☀️ Offer your gold magic to fuel Ramses's global solar grid", "egypt_alliance")
            )
        ),
        "soul_trial" to StoryNode(
            text = "Anubis pulls your spectral life force into a dark void to balance your morality against the feather of truth.",
            name = "System",
            bg = "apartment",
            flash = "#800080",
            choices = listOf(
                Choice("🗡️ Brutally corrupt the scales using dark gold magic", "corrupt_scales"),
                Choice("✨ Trust your heroic deeds to withstand the weight", "hero_scales")
            )
        ),
        "corrupt_scales" to StoryNode(
            text = "You channel corrupted violet energy directly into Anubis's scales, shattering them to dust. Your life force snaps back into skin.",
            name = "Musa",
            bg = "apartment",
            flash = "#4b0082",
            deltaStat = DeltaStat(survival = 15, morality = -25),
            choices = listOf(Choice("Stride through the sandstorm to face the Pharaoh", "world_war_grid"))
        ),
        "hero_scales" to StoryNode(
            text = "Your selfless protectiveness glows amber. Anubis nods respectfully, returning your spirit with a protective permanent shielding charm.",
            name = "Anubis",
            bg = "apartment",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -10, morality = 30),
            choices = listOf(Choice("Join forces with the desert vanguard", "world_war_grid"))
        ),
        "egypt_alliance" to StoryNode(
            text = "Ramses links your scar with ancient pyramids, casting a massive golden shield over the map.",
            name = "Ramses the Great",
            bg = "alley",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = 5, morality = 5),
            choices = listOf(Choice("Command the frontline solar batteries", "world_war_grid"))
        ),
        "world_war_grid" to StoryNode(
            text = "The entire planet is locked in a full-scale mythological crisis. Prepare for the world summit showdown.",
            name = "System",
            bg = "alley",
            choices = listOf(Choice("⏩ Advance to Chapter 8", "next_chapter_8"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 8 ---
    private val chapter8Nodes = mapOf(
        "start" to StoryNode(
            text = "You stand atop the World Bank towers looking over an apocalyptic battlefield grid. The eyes of every billionaire, civilian, and immortal king are fixed on you for your final command.",
            name = "Narrator",
            bg = "apartment",
            choices = listOf(
                Choice("👑 [RUTHLESS] Ascend the central pulpit and command pantheons to submit", "tyrant_summit_loop"),
                Choice("🕊️ [HEROIC] Prepare to destroy the Golden Scar and free humanity", "hero_summit_loop"),
                Choice("🧠 [MENTAL DUEL] Fight a agonizing mental duel against the Aurum Worm", "parasite_duel_loop"),
                Choice("🏛️ [CONFRONTATION] Force Zeus, Nero, and Ramses to confess their historical crimes", "pantheon_confrontation_loop")
            )
        ),
        "tyrant_summit_loop" to StoryNode(
            text = "You link your neural signature into the bank network, executing a full lock on billionaire bunkers. The Aurum Worm purrs in ecstasy as you maximize survival metrics.",
            name = "System",
            bg = "apartment",
            flash = "#4b0082",
            deltaStat = DeltaStat(survival = 40, morality = -45),
            choices = listOf(Choice("⏩ Unleash the ultimate Sovereign gold wave", "brutal_god_ending_node"))
        ),
        "hero_summit_loop" to StoryNode(
            text = "Your left lung crystallizes into gold lattice. Yet as you look at lower-district families in bunkers, your amber aura flares. You raise a runic blade to destroy the Scar.",
            name = "Musa",
            bg = "apartment",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -55, morality = 50),
            choices = listOf(Choice("⏩ Plunge the blade straight into your gold scar", "mortal_peace_ending_node"))
        ),
        "parasite_duel_loop" to StoryNode(
            text = "You claw at your face as the Aurum Worm screams inside your skull. Through sheer human free will, you lock the parasite inside a psychological containment loop.",
            name = "The Aurum Worm",
            bg = "apartment",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = -35, morality = 15),
            choices = listOf(
                Choice("👑 Claim absolute universal control", "tyrant_summit_loop"),
                Choice("🕊️ Dismantle the tracking net forever", "hero_summit_loop")
            )
        ),
        "pantheon_confrontation_loop" to StoryNode(
            text = "You force the wounded leaders of the old world to sit in their ruin, detailing how their greed enslaved the lower districts for generations.",
            name = "Musa",
            bg = "apartment",
            choices = listOf(
                Choice("👑 Unlock the central pulpit for absolute control", "tyrant_summit_loop"),
                Choice("🕊️ Execute the human liberation sequence", "hero_summit_loop")
            )
        ),
        "brutal_god_ending_node" to StoryNode(
            text = "Zeus, Nero, Ramses, and every mortal billionaire turn instantly into frozen gold statues. You sit alone on a throne of solid gold bones.",
            name = "The Golden Sovereign",
            bg = "apartment",
            flash = "#ff0000",
            choices = listOf(Choice("⏩ Advance into Chapter 9", "next_chapter_9"))
        ),
        "mortal_peace_ending_node" to StoryNode(
            text = "A blinding white light engulfs the planet. The magic of ancient pantheons evaporates into nothingness, freeing humanity.",
            name = "Musa",
            bg = "alley",
            flash = "#ffffff",
            choices = listOf(Choice("⏩ Advance into Chapter 9", "next_chapter_9"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 9 ---
    private val chapter9Nodes = mapOf(
        "start" to StoryNode(
            text = "Odin Allfather descends upon a metallic eight-legged steed flanked by Thor: 'Musa! Hand over the Golden Scar or face total ragnarok.'",
            name = "Odin Allfather",
            bg = "alley",
            flash = "#800080",
            choices = listOf(
                Choice("🤝 Betray Mansa Musa II's locations to Odin for safety", "betray_mansa"),
                Choice("⚔️ Rebel with absolute free will and attack Odin directly", "fight_odin_check"),
                Choice("🏃‍♂️ Order a strategic retreat into subterranean catacombs", "tactical_retreat")
            )
        ),
        "betray_mansa" to StoryNode(
            text = "You hand over encryption frequencies to Mansa's corporate fortress. Thor obliterates the human resistance base.",
            name = "Thor",
            bg = "alley",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = 20, morality = -35),
            choices = listOf(Choice("Claim your blood-money commission", "norse_outpost"))
        ),
        "fight_odin_check" to StoryNode(
            text = "You unleash a jet of gold magic, but Gungnir deflects it instantly, sending a punishing shockwave through your neural grid.",
            name = "System",
            bg = "apartment",
            flash = "#ff0000",
            deltaStat = DeltaStat(survival = -45, morality = 15),
            choices = listOf(Choice("Stagger backward into the smoke", "norse_outpost"))
        ),
        "tactical_retreat" to StoryNode(
            text = "You drop smoke barriers and slip down a ventilation shaft into the metro grid, saving your faction from a massacre.",
            name = "Narrator",
            bg = "alley",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = 10, morality = 20),
            choices = listOf(Choice("Regroup inside the concrete industrial bunkers", "norse_outpost"))
        ),
        "norse_outpost" to StoryNode(
            text = "Norse dreadnoughts patrol skies while remnants of Roman Centurions attempt to lock down lower districts.",
            name = "System",
            bg = "alley",
            choices = listOf(Choice("⏩ Advance to Chapter 10", "next_chapter_10"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 10 ---
    private val chapter10Nodes = mapOf(
        "start" to StoryNode(
            text = "Inside the industrial sector, Emperor Nero stands unprotected near a damaged terminal, his defensive legions distracted by Norse air strikes.",
            name = "System",
            bg = "apartment",
            choices = listOf(
                Choice("🗡️ Execute a brutal, silent assassination on Nero", "assassinate_nero"),
                Choice("🛡️ Protect fleeing human refugees by drawing Nero's artillery fire", "save_refugees_check")
            )
        ),
        "assassinate_nero" to StoryNode(
            text = "You plunge golden-charged hands into Nero's neural link. His circuits flood with molten gold as you tear the master legion keycard from his armor.",
            name = "Musa",
            bg = "apartment",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = 15, morality = -30),
            choices = listOf(Choice("Access his master automated drone network", "throne_room_approach"))
        ),
        "save_refugees_check" to StoryNode(
            text = "You project a massive physical barrier over trapped citizens. Heavy plasma cannons shatter your armor, but families escape safely.",
            name = "Narrator",
            bg = "alley",
            flash = "#ff0000",
            deltaStat = DeltaStat(survival = -40, morality = 35),
            choices = listOf(Choice("Drag your bleeding body to the central fortress", "throne_room_approach"))
        ),
        "throne_room_approach" to StoryNode(
            text = "You ascend to the High Citadel overlooking the grid. The throne of the old world sits empty, waiting for a ruler.",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Step onto the ultimate command balcony", "end_of_chapter"))
        ),
        "end_of_chapter" to StoryNode(
            text = "Sovereign trajectory calculation complete. Synchronizing destiny arrays... Loading Chapter 11.",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Advance to Chapter 11", "next_chapter_11"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 11 ---
    private val chapter11Nodes = mapOf(
        "start" to StoryNode(
            text = "You stand on the central command deck. Your cumulative historical path choices have unlocked the final core alignments of the timeline saga.",
            name = "Narrator",
            bg = "apartment",
            choices = listOf(
                Choice("👑 [RUTHLESS PATH] Claim Nero's stolen empire and enslave gods and humans", "ruthless_empire_ending"),
                Choice("🕊️ [HEROIC PATH] Disperse all your hoarded gold assets back to the public", "hero_republic_ending")
            )
        ),
        "ruthless_empire_ending" to StoryNode(
            text = "Embracing ruthless nature, you swipe assassination keys and activate automated defense turrets globally, turning earth into your personal gold mining colony. [THE ABSOLUTE GOLDEN EMPEROR ENDING]",
            name = "Musa",
            bg = "apartment",
            flash = "#4b0082",
            choices = listOf(Choice("🔄 Reset the grand timeline loop", "next_chapter_1"))
        ),
        "hero_republic_ending" to StoryNode(
            text = "Choosing absolute selflessness, you link your gold scar to the central bank and detonate your energy signature, showering the globe with pure wealth-current. [THE FREE REPUBLIC ENDING]",
            name = "Musa",
            bg = "alley",
            flash = "#ffffff",
            choices = listOf(Choice("🔄 Reset the grand timeline loop", "next_chapter_1"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 12 ---
    private val chapter12Nodes = mapOf(
        "start" to StoryNode(
            text = "City lights morph into bleeding crimson. Your gold scar splits open, whispering inside your skull: 'Feed me blood, or I will consume your flesh from within.' Your magic is a predatory parasite.",
            name = "The Aurum Worm",
            bg = "alley",
            flash = "#ff3333",
            choices = listOf(
                Choice("🧠 [PSYCHOLOGICAL] Feed the parasite by executing trapped corporate hostages", "brutal_sacrifice"),
                Choice("🫁 [MUTILATION] Starve the parasite to protect them, letting lungs calcify into gold", "starve_parasite_check")
            )
        ),
        "brutal_sacrifice" to StoryNode(
            text = "Molten gold erupts from the eyes of corporate hostages, sealing mouths shut into screaming metal statues. The parasite purrs inside your brain.",
            name = "Musa",
            bg = "alley",
            flash = "#800080",
            deltaStat = DeltaStat(survival = 30, morality = -45),
            choices = listOf(Choice("Wipe gold flakes from your bleeding eyes", "hades_descent"))
        ),
        "starve_parasite_check" to StoryNode(
            text = "You shield the prisoners. The parasite constricts your chest cavity. You cough up blood as your left lung crystallizes into dead bullion.",
            name = "System",
            bg = "alley",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = -50, morality = 40),
            choices = listOf(Choice("Drag your mutilated body into the cathedral", "hades_descent"))
        ),
        "hades_descent" to StoryNode(
            text = "The ground collapses. You plummet into the glowing underworld. Hades—Sovereign of the Dead—awaits upon a throne of skulls.",
            name = "Hades",
            bg = "alley",
            flash = "#050508",
            choices = listOf(
                Choice("💀 Sacrifice your closest mentor's soul to Hades to buy passage", "betray_friend_soul"),
                Choice("⚔️ Fight the Lord of the Dead using your decaying magic", "fight_hades_check")
            )
        ),
        "betray_friend_soul" to StoryNode(
            text = "You trade your mentor's lingering spirit to Hades. Shadowy gates open, allowing you to ascend while echoes of screams fill your mind.",
            name = "Narrator",
            bg = "alley",
            flash = "#4b0082",
            deltaStat = DeltaStat(survival = 15, morality = -40),
            choices = listOf(Choice("⏩ Advance into Chapter 13", "next_chapter_13"))
        ),
        "fight_hades_check" to StoryNode(
            text = "Shadows strip your skin, tearing away golden tracking marks. You are cast into the weeping pits of Tartarus.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            deltaStat = DeltaStat(survival = -45, morality = 20),
            choices = listOf(Choice("⏩ Crawl out of ash pits into Chapter 13", "next_chapter_13"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 13 ---
    private val chapter13Nodes = mapOf(
        "start" to StoryNode(
            text = "Roman and Egyptian gods combine into a tyrannical coalition, using an ancient ritual to drain the lifeforce of lower district infants.",
            name = "System",
            bg = "apartment",
            choices = listOf(
                Choice("🩸 Use your parasite's execution spell to violently drain the army", "apocalyptic_slaughter"),
                Choice("🧬 Hook your heartbeat to the grid as a living battery to shield children", "eternal_battery_check")
            )
        ),
        "apocalyptic_slaughter" to StoryNode(
            text = "Millions of enemy soldiers explode as blood turns into razor gold needles. You laugh like a manic god amidst the planetary graveyard.",
            name = "Musa",
            bg = "apartment",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = 40, morality = -60),
            choices = listOf(Choice("Stride toward the cosmic core terminal", "abyssal_citadel"))
        ),
        "eternal_battery_check" to StoryNode(
            text = "You plunge hot copper cables into your gold scar, routing power through your nervous system. Exposed metallic bone burns, but kids survive.",
            name = "Narrator",
            bg = "apartment",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -45, morality = 50),
            choices = listOf(Choice("Drag your skeletal frame to the final platform", "abyssal_citadel"))
        ),
        "abyssal_citadel" to StoryNode(
            text = "A bleeding cosmic eye looks down from cracked skies at the ruined planet.",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Step into Chapter 14", "next_chapter_14"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 14 ---
    private val chapter14Nodes = mapOf(
        "start" to StoryNode(
            text = "The cosmic eye blinks. The universe awaits your absolute final decision. The parasite inside demands flesh.",
            name = "Narrator",
            bg = "apartment",
            choices = listOf(
                Choice("👑 [UTTER DEPRAVITY] Fully fuse with Aurum Worm, shattering earth into dead gold rock", "cosmic_horror_ending"),
                Choice("🕊️ [ABSOLUTE MARTYRDOM] Force parasite to consume itself, erasing your name from history", "oblivion_ending")
            )
        ),
        "cosmic_horror_ending" to StoryNode(
            text = "Your body tears apart as a colossal cosmic serpent of liquid gold bursts from your spine, compressing Earth into a dead gold sphere forever. [THE HORRIFIC COSMIC SOVEREIGN ENDING]",
            name = "The Void Entity",
            bg = "apartment",
            flash = "#4b0082",
            choices = listOf(Choice("🔄 Restart the nightmare cycle loop", "next_chapter_1"))
        ),
        "oblivion_ending" to StoryNode(
            text = "You force the parasite to feed on its own core. Your existence is wiped from timeline, resetting the world to a peaceful age. [THE OBLIVION MARTYR ENDING]",
            name = "System",
            bg = "alley",
            flash = "#ffffff",
            choices = listOf(Choice("🔄 Restart the nightmare cycle loop", "next_chapter_1"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 15 ---
    private val chapter15Nodes = mapOf(
        "start" to StoryNode(
            text = "CHAPTER 15: THE ASHEN THRESHOLD. Standing before River Phlegethon—a rushing torrent of liquid white-hot gold bullion and boiling blood separating you from the deepest vault.",
            name = "Narrator",
            bg = "alley",
            flash = "#ff3333",
            choices = listOf(
                Choice("👣 Wade deep into the searing river of molten gold", "c15_p1_pain"),
                Choice("👁️ Commune directly with parasite, giving it vision control", "c15_p1_blind")
            )
        ),
        "c15_p1_pain" to StoryNode(
            text = "Boiling gold vaporizes skin on shins. Parasite knits gold mesh across nerve endings to keep you moving forward.",
            name = "Musa",
            bg = "alley",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = -25, morality = 5),
            choices = listOf(Choice("⏩ Press deeper into current", "c15_p2_current"))
        ),
        "c15_p1_blind" to StoryNode(
            text = "Black tendrils grow from scar puncturing pupils. River parts in fear before sonar grid of pure greed.",
            name = "The Aurum Worm",
            bg = "alley",
            flash = "#050508",
            deltaStat = DeltaStat(survival = 10, morality = -25),
            choices = listOf(Choice("⏩ Walk blindly across dried riverbed", "c15_p2_current"))
        ),
        "c15_p2_current" to StoryNode(
            text = "Spectral legionnaire hands erupt from sludge, trying to drag you into economic captivity.",
            name = "Narrator",
            bg = "alley",
            choices = listOf(
                Choice("🗡️ Stomp spectral skulls into dust to recharge core", "c15_p3_brutal"),
                Choice("🤝 Allow them to sap life force to grant temporary peace", "c15_p3_hero")
            )
        ),
        "c15_p3_brutal" to StoryNode(
            text = "Localized shockwave pulverizes fragile souls, vacuuming energy into scar. Path shifts deep into cruelty.",
            name = "Musa",
            bg = "alley",
            flash = "#800080",
            deltaStat = DeltaStat(survival = 15, morality = -20),
            choices = listOf(Choice("⏩ Climb up ash-slicked northern banks", "c15_p4_summit"))
        ),
        "c15_p3_hero" to StoryNode(
            text = "You let spirits drink vital essence until they fade peacefully. You stagger onto shoreline weak but glowing like a golden beacon.",
            name = "Narrator",
            bg = "alley",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -20, morality = 25),
            choices = listOf(Choice("⏩ Drag limbs up northern banks", "c15_p4_summit"))
        ),
        "c15_p4_summit" to StoryNode(
            text = "Peak of Obsidian Ridge. Gate guarded by King Midas—peeling rusted gold skin and scepter wrapped in barbed wire.",
            name = "King Midas",
            bg = "apartment",
            choices = listOf(
                Choice("⚔️ Direct Combat: Attempt to vaporize Midas using raw magic", "c15_p5_battle"),
                Choice("🧠 Psychological: Trick Midas into touching his own core", "c15_p5_trick")
            )
        ),
        "c15_p5_battle" to StoryNode(
            text = "Midas absorbs gold magic effortlessly and smashes barbed wire scepter into your ribs, splintering bones.",
            name = "System",
            bg = "apartment",
            flash = "#ff0000",
            deltaStat = DeltaStat(survival = -40, morality = 0),
            choices = listOf(Choice("⏩ Fall back to shadow crevices", "terminal_approach"))
        ),
        "c15_p5_trick" to StoryNode(
            text = "Lock his wrist using precision kinetic inversion charm, forcing golden fingers against his chest plate to implode him into dust.",
            name = "Musa",
            bg = "apartment",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = 5, morality = 10),
            choices = listOf(Choice("⏩ Step through shattered gate remains", "terminal_approach"))
        ),
        "terminal_approach" to StoryNode(
            text = "Catwalk over ocean of molten gold. World Financial Ledger Engine heart wrapped in iron chains. Zeus descends in gold armor alongside Nero in heavy mech.",
            name = "Nero & Zeus",
            bg = "apartment",
            flash = "#00ffff",
            choices = listOf(
                Choice("⚔️ Channel Aurum Worm to rip mech apart and tear Zeus down", "god_war_brutal"),
                Choice("🧠 Offer link as Trojan virus to fry systems from within", "trojan_virus_check"),
                Choice("🏃‍♂️ Dive off catwalk into molten gold ocean", "molten_dive")
            )
        ),
        "god_war_brutal" to StoryNode(
            text = "Scream as wires rip through air. Force parasite into mech core to explode Nero. Grab Zeus by throat until divine veins turn into solid gold lead.",
            name = "Musa",
            bg = "apartment",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = -65, morality = -40),
            choices = listOf(Choice("Crawl toward mechanical heart terminal", "final_core_confrontation"))
        ),
        "trojan_virus_check" to StoryNode(
            text = "Fake surrender. Scar links into central bank network, releasing parasite virus as Trojan plague paralyzing Zeus and Nero.",
            name = "System",
            bg = "apartment",
            flash = "#800080",
            deltaStat = DeltaStat(survival = -35, morality = 15),
            choices = listOf(Choice("Break link and stagger to ledger controls", "final_core_confrontation"))
        ),
        "molten_dive" to StoryNode(
            text = "Dive into boiling sea of white-hot liquid gold. Parasite spins scale cocoon to bypass security perimeter.",
            name = "Narrator",
            bg = "apartment",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = -20, morality = 5),
            choices = listOf(Choice("Look up at pulsing heart of network grid", "final_core_confrontation"))
        ),
        "final_core_confrontation" to StoryNode(
            text = "Pharaoh Ramses hologram flickers: 'Pull master server levers to rewrite economic DNA of cosmos.'",
            name = "Ramses Hologram",
            bg = "apartment",
            flash = "#ffaa00",
            choices = listOf(
                Choice("👑 Reverse extraction pumps to siphon mortal lifeforce into scar", "end_of_chapter_15_dark"),
                Choice("🕊️ Overload engine arrays to redistribute wealth back to slums", "end_of_chapter_15_light")
            )
        ),
        "end_of_chapter_15_dark" to StoryNode(
            text = "Pipes turn deep violet as machine drains life currents. Loading Chapter 16 data logs...",
            name = "System",
            bg = "apartment",
            flash = "#4b0082",
            choices = listOf(Choice("⏩ Initialize Chapter 16", "next_chapter_16"))
        ),
        "end_of_chapter_15_light" to StoryNode(
            text = "Machine whirs with radiant amber light as currency networks fracture. Loading Chapter 16 data logs...",
            name = "System",
            bg = "apartment",
            flash = "#ffffff",
            choices = listOf(Choice("⏩ Initialize Chapter 16", "next_chapter_16"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 16 ---
    private val chapter16Nodes = mapOf(
        "start" to StoryNode(
            text = "The sirens are melting. The global financial network disruption warped reality. Sky torn open into pixelated static and runic symbols.",
            name = "System",
            bg = "alley",
            flash = "#050508",
            choices = listOf(
                Choice("👁️ [DARK PATH] Order Aurum Worm to feast on fleeing military forces", "dark_path_start"),
                Choice("🛡️ [LIGHT PATH] Project protective barrier over crumbling refugee sanctuary", "light_path_start")
            )
        ),
        "dark_path_start" to StoryNode(
            text = "Violet eyes burn. Tendrils burrow into concrete, boiling blood of centurions into razor gold shards.",
            name = "Musa",
            bg = "alley",
            flash = "#800080",
            deltaStat = DeltaStat(survival = 40, morality = -50),
            choices = listOf(
                Choice("March toward high-rise tower to claim throne", "dark_citadel_approach"),
                Choice("Execute cowering civilian corporate elites", "execute_hostages")
            )
        ),
        "light_path_start" to StoryNode(
            text = "Plunge bare right hand into high-voltage street grid to erect amber kinetic shield over cathedral refugees.",
            name = "Narrator",
            bg = "alley",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -55, morality = 45),
            choices = listOf(Choice("Drag skeletal frame toward central bunker", "light_bunker_approach"))
        ),
        "execute_hostages" to StoryNode(
            text = "Liquefy gold jewelry inside hostages' chests, turning corporate board into screaming gold trophies.",
            name = "Musa",
            bg = "alley",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = 15, morality = -35),
            choices = listOf(Choice("Stride over metallic bodies to high-rise tower", "dark_citadel_approach"))
        ),
        "dark_citadel_approach" to StoryNode(
            text = "Ascend World Bank tower to face Mansa Musa II on glass command deck behind anti-matter turrets.",
            name = "Mansa Musa II",
            bg = "apartment",
            flash = "#4b0082",
            choices = listOf(Choice("⚔️ Rip through automated defenses and claim financial codes", "dark_final_showdown"))
        ),
        "light_bunker_approach" to StoryNode(
            text = "Inside bunker, Serena Kojo catches collapsing frame: 'Let me excise the parasite before network detonates central banks.'",
            name = "Serena Kojo",
            bg = "apartment",
            flash = "#ffffff",
            choices = listOf(
                Choice("🧠 Allow Serena to perform agonizing surgery to remove Aurum Worm", "surgery_light_path"),
                Choice("🏃‍♂️ Sprint into wasteland to draw orbital target locks away from bunker", "wasteland_dash")
            )
        ),
        "dark_final_showdown" to StoryNode(
            text = "Turn defense field into gold dust. Download planetary encryption algorithms straight into gold scar.",
            name = "System",
            bg = "apartment",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = -20, morality = -40),
            choices = listOf(Choice("⏩ Claim absolute global throne in Chapter 17", "next_chapter_17"))
        ),
        "surgery_light_path" to StoryNode(
            text = "Laser-scalpel plunges into scar. Aurum Worm shrivels into dead ash as human free will tears it from flesh.",
            name = "Narrator",
            bg = "apartment",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -40, morality = 50),
            choices = listOf(Choice("⏩ Crawl toward terminal grid in Chapter 17", "next_chapter_17"))
        ),
        "wasteland_dash" to StoryNode(
            text = "Sprint across cracked concrete as orbital plasma strikes hit, shielding bunker survivors.",
            name = "Musa",
            bg = "alley",
            flash = "#ffcc00",
            deltaStat = DeltaStat(survival = -60, morality = 45),
            choices = listOf(Choice("⏩ Collapse in radioactive ashes in Chapter 17", "next_chapter_17"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 17 ---
    private val chapter17Nodes = mapOf(
        "start" to StoryNode(
            text = "Temporal distortion field settles into absolute silence. The universe stands frozen waiting for your final thought.",
            name = "System",
            bg = "apartment",
            flash = "#050508",
            choices = listOf(
                Choice("👑 [CONFIRM RUTHLESS] Unleash planetary transaction lock code to seal tyrannical empire", "tyrant_climax"),
                Choice("🕊️ [CONFIRM HEROIC] Disperse final remnants of energy to dissolve gold magic forever", "hero_climax")
            )
        ),
        "tyrant_climax" to StoryNode(
            text = "Mainframe glass console integrates encryption algorithms into scar. Citizens and soldiers freeze as tracking runes burn into skin.",
            name = "The Golden Sovereign",
            bg = "apartment",
            flash = "#4b0082",
            deltaStat = DeltaStat(survival = 50, morality = -100),
            choices = listOf(Choice("Step out onto throne balcony to witness silent museum world", "abyssal_tyrant_ending"))
        ),
        "hero_climax" to StoryNode(
            text = "Draw remaining current of Greek lightning, Egyptian solar fire, and Roman weapons into chest as living ground wire.",
            name = "Musa",
            bg = "alley",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = -90, morality = 100),
            choices = listOf(Choice("Plunge levers down to let light wash planet clean", "immortal_martyr_ending"))
        ),
        "abyssal_tyrant_ending" to StoryNode(
            text = "EPILOGUE: Every living being frozen into solid gold statues. You reign over an eternal graveyard forever. [THE RUTHLESS MYTHOLOGICAL TYRANT ENDING REACHED]",
            name = "System",
            bg = "apartment",
            flash = "#4b0082",
            choices = listOf(Choice("🔄 Reset the Cosmic Cycle (Return to Main Menu)", "next_chapter_1"))
        ),
        "immortal_martyr_ending" to StoryNode(
            text = "EPILOGUE: Colossal wave of warm amber light erupts from chest. Tracking runes burn away. Mankind is free. [THE IMMORTAL HUMAN MARTYR ENDING REACHED]",
            name = "System",
            bg = "alley",
            flash = "#ffffff",
            choices = listOf(Choice("🔄 Reset the Cosmic Cycle (Return to Main Menu)", "next_chapter_1"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 18 (SIDE QUEST 1) ---
    private val chapter18Nodes = mapOf(
        "start" to StoryNode(
            text = "Uncovering a room walled with glowing jade brick beneath central bank. Thoth Crystalline Tablet details method to safely remove Aurum Worm.",
            name = "Thoth Archive",
            bg = "apartment",
            flash = "#00ffcc",
            choices = listOf(
                Choice("🧠 Decipher scroll's ancient codes to increase defensive shielding metrics", "decipher_scroll"),
                Choice("💥 Smash tablet violently to absorb raw cosmic energy", "brutal_smash_scroll")
            )
        ),
        "decipher_scroll" to StoryNode(
            text = "Tablet dissolves into warm amber dust coating skin, reinforcing survival tracking bar significantly.",
            name = "System",
            bg = "apartment",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = 25, morality = 10),
            choices = listOf(Choice("Return to main banking sector corridors", "end_of_sidequest"))
        ),
        "brutal_smash_scroll" to StoryNode(
            text = "Solid gold fist smashes scroll into emerald shrapnel. Rush of power burns with malicious authority.",
            name = "Musa",
            bg = "apartment",
            flash = "#ff3333",
            deltaStat = DeltaStat(survival = -10, morality = -20),
            choices = listOf(Choice("Stride out of ruined archive chamber", "end_of_sidequest"))
        ),
        "end_of_sidequest" to StoryNode(
            text = "Side-quest logic parameters synchronized with master timeline structures.",
            name = "System",
            bg = "alley",
            choices = listOf(Choice("⏩ Re-enter Main Story Chapter 16", "next_chapter_16"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    // --- CHAPTER 19 (SIDE QUEST 2) ---
    private val chapter19Nodes = mapOf(
        "start" to StoryNode(
            text = "High-tech tactical furnace built by Asgardian engineers smelting Thor's shattered war armor into raw cosmic lead.",
            name = "Asgardian Forge",
            bg = "alley",
            flash = "#ffaa00",
            choices = listOf(
                Choice("🛡️ Forge protective metallic alloy shield to insulate refugees", "forge_shield"),
                Choice("🗡️ Craft anti-deity gold blade to execute cosmic entities", "forge_blade")
            )
        ),
        "forge_shield" to StoryNode(
            text = "Heavy shimmering buckler drops from automated assembly line, giving team tactical coverage.",
            name = "Narrator",
            bg = "alley",
            flash = "#ffffff",
            deltaStat = DeltaStat(survival = 15, morality = 20),
            choices = listOf(Choice("Leave industrial zone with gear", "end_of_sidequest_2"))
        ),
        "forge_blade" to StoryNode(
            text = "Liquid metal forced into jagged blade shape glowing with violet electrical aura.",
            name = "Musa",
            bg = "alley",
            flash = "#800080",
            deltaStat = DeltaStat(survival = -5, morality = -30),
            choices = listOf(Choice("Sheathe weapon and step out into rain", "end_of_sidequest_2"))
        ),
        "end_of_sidequest_2" to StoryNode(
            text = "Tactical asset acquisition records updated successfully inside engine logs.",
            name = "System",
            bg = "apartment",
            choices = listOf(Choice("⏩ Re-enter Main Story Chapter 17", "next_chapter_17"))
        ),
        "defeat" to StoryNode(
            text = "Your survival vitality hits 0%. The golden tracking runes on your skin shatter as your life force fades into the dark rain.",
            name = "System",
            bg = "alley",
            flash = "#ff0000",
            choices = emptyList()
        )
    )

    val LORE_ENTRIES = listOf(
        CodexEntry("Musa", "Character", "Protagonist born with a glowing gold scar that transmutates objects into solid gold bullion and connects him to ancient cosmic wealth-magic.", "ic_game_icon"),
        CodexEntry("Albus Kojo", "Character", "Musa's former mentor and wizard who bound himself to the Neo-Ministry Bank for infinite resources.", "ic_game_icon"),
        CodexEntry("Mansa Musa II", "Character", "The billionaire corporate titan ruling the Southern Hemisphere with a massive cybernetic combat mech suit.", "ic_game_icon"),
        CodexEntry("Serena Kojo", "Character", "Albus Kojo's daughter and lead field surgeon of the human resistance movement.", "ic_game_icon"),
        CodexEntry("The Olympus Syndicate", "Pantheon", "Greek deities led by Zeus and Hermes operating high-tech lightning and obsidian war technology.", "ic_game_icon"),
        CodexEntry("Roman Centurion Elite", "Pantheon", "Cybernetic gladiators and mechanized armies commanded by Emperor Nero enforcing strict economic martial law.", "ic_game_icon"),
        CodexEntry("Egyptian Solar Empire", "Pantheon", "Ancient desert deities led by Pharaoh Ramses the Great and Anubis utilizing solar energy shields.", "ic_game_icon"),
        CodexEntry("Norse Ragnarok Vanguard", "Pantheon", "Primordial cosmic forces led by Odin Allfather and Thor descending on dreadnoughts.", "ic_game_icon"),
        CodexEntry("The Golden Scar", "Artifact", "The glowing mark on Musa's skin that grants the power to manipulate wealth and matter.", "ic_game_icon"),
        CodexEntry("The Aurum Worm", "Artifact", "A living, predatory cosmic parasite residing inside Musa's scar demanding blood and energy.", "ic_game_icon"),
        CodexEntry("Anti-Bullion Core", "Artifact", "A massive dark crystalline mass at the center of the Neo-Ministry Bank controlling global tracking data.", "ic_game_icon")
    )
}
