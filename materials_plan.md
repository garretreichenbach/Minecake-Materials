# Minecake Materials - Silent Gear Material Plan

## Custom Materials

| Material | Tier | Crafting Item | Key Traits | Theme | Stats Summary |
|----------|------|---------------|------------|-------|---------------|
| **Mythrite** | Diamond+ | `minecake:mythrite_ingot` | `stellar`, `malleable` | Legendary alloy | High durability (1800), strong damage (3.5), good speed (7.0), enchantability 18 |
| **Voidcrystal** | Diamond | `minecake:voidcrystal` | `reach`, `moonwalker` | End-dimension crystal | Extreme durability (2200), high magic damage (4.0), slow harvest (5.0), low enchantability 8 |
| **Frosteel** | Iron+ | `minecake:frosteel_ingot` | `flexible`, `aquatic` | Ice-infused steel | Moderate durability (400), fast attack speed (+0.2), good harvest (7.5), enchantability 14 |
| **Sunforged** | Diamond | `minecake:sunforged_ingot` | `lustrous`, `flame_ward` | Solar radiance | Good durability (1400), strong armor (18), high enchantability 22, moderate damage (2.5) |
| **Bloodthorn** | Iron | `minecake:bloodthorn` | `jagged`, `venom` | Nether plant, glass cannon | Low durability (180), very high damage (4.5), fast attack (+0.3), low armor (6) |
| **Aetherglass** | Iron | `minecake:aetherglass_shard` | `holy`, `lucky` | Ethereal crystal, high magic | Low durability (200), high magic damage (5.0), high enchantability 28, very low armor (4) |

## Aether Materials

| Material | Tier | Crafting Item | Key Traits | Theme | Stats Summary |
|----------|------|---------------|------------|-------|---------------|
| **Skyroot** | Wood | `aether:skyroot_planks` | `lucky` | Aether wood, double drops | Durability 59, damage 0.0, harvest speed 2.0, enchantability 15 |
| **Holystone** | Stone | `aether:holystone` | `gold_digger` | Aether stone, bonus drops | Durability 131, damage 1.0, harvest speed 4.0, enchantability 5 |
| **Zanite** | Iron | `aether:zanite_gemstone` | `accelerate`, `jagged` | Strengthens when damaged | Durability 250, damage 2.0, harvest speed 6.0, enchantability 9 |
| **Gravitite** | Diamond | `aether:enchanted_gravitite` | `moonwalker`, `bounce` | Anti-gravity ore | Durability 1561, damage 3.0, harvest speed 8.0, enchantability 10 |
| **Ambrosium** | Coating only | `aether:ambrosium_shard` | `renew`, `lustrous` | Divine energy coating | Coating: +0.5 magic damage, +5 enchantability, slow self-repair |

## Eternal Starlight Materials

| Material | Tier | Crafting Item | Key Traits | Theme | Stats Summary |
|----------|------|---------------|------------|-------|---------------|
| **Deepsilver** | Iron+ | `eternal_starlight:deepsilver_ingot` | `flexible`, `light` | Swamp silver, mobility | Durability 300, damage 2.0, harvest speed 6.5, armor 16, enchantability 12 |
| **Glacite** | Diamond- | `eternal_starlight:glacite_shard` | `brittle`, `sharp` | Ice crystal, glass cannon | Durability 400, damage 3.5, harvest speed 8.5, low armor (10), enchantability 16 |
| **Thermal Springstone** | Diamond | `eternal_starlight:thermal_springstone_ingot` | `magmatic`, `fireproof` | Fire-forged metal | Durability 1200, damage 3.0, harvest speed 7.0, armor 17, enchantability 10 |
| **Aethersent** | Diamond+ | `eternal_starlight:aethersent_ingot` | `stellar`, `mighty` | Cosmic meteor metal | Durability 1600, damage 3.5, harvest speed 7.5, armor 18, enchantability 15 |
| **Golem Steel** | Netherite | `eternal_starlight:golem_steel_ingot` | `sturdy`, `bastion` | Boss-drop tank material | Durability 2031, damage 4.0, harvest speed 9.0, armor 22, toughness 3.0, enchantability 12 |
| **Unrealium** | Endgame | `eternal_starlight:unrealium_ingot` | `indestructible`, `mighty` | Ultimate alloy | Durability 3000, damage 5.0, harvest speed 10.0, armor 24, toughness 4.0, enchantability 18 |

## Custom Material Obtaining Methods

> **Note:** Custom materials require a companion mod (`minecake`) to handle custom items and transformation logic. No new worldgen is added — the map is already live.

### Mythrite (`minecake:mythrite_ingot`)
- **Method:** Lightning Strike Ritual
- **Process:** Drop `eternal_starlight:aethersent_ingot` on the ground, then strike it with lightning (natural or Channeling trident). Each Aethersent Ingot converts 1:1 into a Mythrite Ingot.
- **Range:** Lightning must strike within ~2 blocks of the dropped item.
- **Mod code required:** Lightning strike event listener, item entity detection & replacement, particle/sound effects.
- **Advancement:** Custom advancement awarded when a player first picks up Mythrite Ingot.
- **Lore:** The cosmic energy of Aethersent metal, when supercharged by lightning, crystallizes into the legendary alloy Mythrite.

### Voidcrystal (`minecake:voidcrystal`)
- **Method:** Dragon's Breath Infusion
- **Process:** Throw Amethyst Clusters into a pool of Dragon's Breath (splash the ground with Dragon's Breath bottles to create lingering area effect clouds, then drop Amethyst Clusters into the cloud). The amethyst absorbs void energy and transforms into Voidcrystals.
- **Mod code required:** Detect Amethyst Cluster item entities inside Dragon's Breath area effect clouds, replace with Voidcrystals.
- **Lore:** Amethyst, already attuned to resonance, becomes a conduit for the Ender Dragon's void energy — warping into the dense, gravity-defying crystal known as Voidcrystal.

### Frosteel (`minecake:frosteel_ingot`)
- **Method:** Glacite Infusion (Crafting Recipe)
- **Process:** Combine Iron Ingot + Glacite Shard at a smithing table to produce a Frosteel Ingot.
- **Mod code required:** None — datapack recipe only.
- **Lore:** The crystalline frost of Eternal Starlight's Glacite, fused into iron, creates a lightweight alloy that never loses its chill — moving fluidly through water as if it were air.

### Sunforged (`minecake:sunforged_ingot`)
- **Method:** Sunlight Anvil Ritual
- **Process:** Place a Gold Block under open sky during daytime (clear weather). Strike it with a Channeling trident — instead of calling lightning, the concentrated sunlight superheats the gold, transforming the block into 9 Sunforged Ingots.
- **Mod code required:** Trident strike event listener on Gold Blocks, check for daytime + clear weather + sky access, replace block with dropped Sunforged Ingots, custom particle/sound effects (golden burst).
- **Lore:** Gold has always hungered for the sun. When struck with divine force under an open sky, the metal drinks in pure daylight and is reborn — radiant, warm, and unyielding.

### Bloodthorn (`minecake:bloodthorn`)
- **Method:** Blood Sacrifice
- **Process:** Kill a hostile mob within ~3 blocks of a placed Wither Rose. The rose absorbs the creature's life force and transforms into a dropped Bloodthorn item.
- **Mod code required:** Mob death event listener, proximity check to Wither Rose blocks, replace the Wither Rose block with air and spawn a Bloodthorn item, custom particle effects (red/dark particles rising from the rose).
- **Lore:** The Wither Rose feeds on death. When soaked in the blood of a fallen creature, its thorns harden and its petals twist into a jagged, venomous spine — eager to claim more.

### Aetherglass (`minecake:aetherglass_shard`)
- **Method:** Aether Fusion (Crafting Recipe)
- **Process:** Combine Amethyst Shard + Ambrosium Shard + Glass at a smithing table to produce Aetherglass Shards.
- **Mod code required:** None — datapack recipe only.
- **Lore:** When the divine shimmer of Ambrosium meets the natural resonance of amethyst, ordinary glass becomes something more — a fragile, luminous crystal thrumming with holy energy.

## Tier Progression Overview

```
Wood: Skyroot
Stone: Holystone
Iron: Zanite, Bloodthorn, Aetherglass, Frosteel, Deepsilver
Diamond: Glacite, Gravitite, Sunforged, Thermal Springstone, Mythrite, Aethersent
Netherite: Golem Steel, Voidcrystal
Endgame: Unrealium
Coating: Ambrosium
```

## Trait Quick Reference

| Trait | Effect |
|-------|--------|
| `stellar` | Speed/jump boost + self repair |
| `malleable` | Gear sometimes takes less damage (10%/lvl) |
| `reach` | Increases block reach distance |
| `moonwalker` | Reduced gravity on boots |
| `flexible` | Gear occasionally takes less damage (7%/lvl) |
| `aquatic` | Water breathing (full set) + bonus aquatic mob damage |
| `lustrous` | Large harvest speed boost in light |
| `flame_ward` | Fire resistance (full armor set) |
| `jagged` | Attack damage up / ranged down as durability drops |
| `venom` | Poisons targets |
| `holy` | Extra damage to undead |
| `lucky` | Adds luck attribute |
| `gold_digger` | Extra nugget drops |
| `accelerate` | Gains speed stats as damaged |
| `bounce` | Negate fall damage + knockback attackers |
| `renew` | Slowly self-repairs over time |
| `light` | Armor increases movement speed |
| `sharp` | Attack + harvest speed up as damaged |
| `brittle` | Gear sometimes takes extra damage (10%/lvl) |
| `magmatic` | Auto-smelting on harvest tools |
| `fireproof` | Immune to fire/lava destruction |
| `mighty` | Gives Strength and Haste |
| `sturdy` | Gear frequently takes less damage (17%/lvl) |
| `bastion` | Bonus armor points |
| `indestructible` | Prevents all durability loss |
