# Villager Dusk Lite changelog

GitHub snapshots identify source revisions. For an installable JAR, use the [CurseForge file list](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/all). Match both the game version and the loader.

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
