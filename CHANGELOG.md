# Villager Dusk Lite changelog

GitHub snapshots identify source revisions. For an installable JAR, use the [CurseForge file list](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/all). Match both the game version and the loader.

## 2026-12-30 · Epic Fight presets and recipe loading

- Added explicit `buxin:` or `epicfight:` namespaces to 71 weapon definitions. Epic Fight 20.9.7 had looked for those presets under `minecraft:`. The existing attributes and colliders are unchanged.
- Added Forge item checks to five recipes for team items, flags and the Ice and Fire Sword. Forge now skips them when their ingredients or outputs are missing. This does not add the missing items.
- An isolated Forge 47.4.10 GameTest server loaded all 71 expected presets. Recipe parsing errors fell from five to zero, and the same 108 mod recipe IDs loaded before and after the change. Client combat and multiplayer were not tested.

**Still unresolved.** 27 weapons use the bare type `sword`. Both `buxin:sword` and `epicfight:sword` exist and define different attacks. Seven other capability files refer to missing items, and six mob patches refer to missing entities.

## 2026-12-28 · Build and server fixes on main

- Restored the Windows and Unix Gradle launchers and pinned the Gradle 7.5 distribution checksum. Forge runs and archives now use the existing `buxin` ID and version 3.3.8.
- Restored the [ownership interface](src/main/java/net/mcreator/buxin/entity/e_null/NullWeaponEntity.java) used when Null summons a sword, axe, hoe, pickaxe or shovel.
- Null now records each tool’s UUID when it spawns. Older saves that lack the IDs cannot recover them from these fields.
- Kept the config screen and client instance out of dedicated server initialization. The server can now register both arrow entities. The thrown block now uses the same `MISC` category as other projectiles.
- Fixed the `niubi_3hc` recipe to use the redstone dust item.
- Verified `clean build` on Windows with JDK 17, Forge 47.4.10 and cached dependencies. Both JARs passed ZIP integrity checks and contained the 20 configured Mixins and their reference map. No new release was published.
- An isolated Forge GameTest checked the five summoned tools, owner links, UUID save and reload, and recipe registration. Client rendering and multiplayer sessions remain untested.

**Known issues.** The test server logged five other recipes with missing item IDs. Epic Fight 20.9.7 reported 98 unresolved weapon types and seven capability files for missing items. These still need review before a playable release.

## 2026-12-24 · `source-2026-12-24` · Source preview

- [Projectile trail rendering](https://github.com/villager-dusk/villager-dusk-lite/commit/4bc93c44470574566303fa2f8c6326678c04d667) now reuses a list of up to 20 positions per active trail. Both strips read the same list, avoiding a separate history copy for every rendered frame. This applies to the purple obsidian projectile renderer.
- Added [private reporting instructions](SECURITY.md), a template for bug reports and a [compatibility guide](CONTRIBUTING.md#compatibility).
- A simulation compared point order and the history bound. The mod has not been built or tested in game for this snapshot. No frame-rate improvement has been measured.

## Earlier source milestones

| Date (UTC) | Change |
| --- | --- |
| 2026-12-11 | [License metadata](https://github.com/villager-dusk/villager-dusk-lite/commit/320bfb9dfeb9b20cea7ec1499e8c9432f4c8d2db) aligned with the existing AGPL license. |
| 2026-07-22 | [NullEntity update](https://github.com/villager-dusk/villager-dusk-lite/commit/54728f6834602592e5e329b4d8a33587efd0e2ef) changed entity behavior and weapon management. |
| 2026-07-06 | [Forge 1.20.1 source](https://github.com/villager-dusk/villager-dusk-lite/commit/572c50681d0da2d171c714119435e754ffd44ec0) entered the public history. |

## Player releases

The [file history](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/all) lists 3.3.8 for Forge 1.20.1 on June 28, 2026 and [3.3.9 for Forge 1.20.1](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/8544362) on July 31, 2026. Source metadata still reads 3.3.8. Neither binary has been matched to this snapshot. The [wider project timeline](docs/maintenance-history.md) includes modpack announcements and demonstrations.
