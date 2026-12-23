# Villager Dusk Lite

I maintain this **Minecraft Forge 1.20.1** combat mod inspired by Annoying Villagers. Its Java code coordinates NPC decisions, weapon handling and client-side effects.

[Install from CurseForge](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite) · [Build and contribute](CONTRIBUTING.md) · [Release timeline](docs/maintenance-history.md) · [Community videos](docs/community-videos.md) · [Website](https://villager-dusk.github.io/)

**Choose the right version.** This [AGPL-3.0-only](LICENSE) tree identifies itself as **3.3.8** in [mods.toml](src/main/resources/META-INF/mods.toml). CurseForge also distributes 3.3.9 and a separately licensed 1.19.2 line. For play, use the release file and dependencies for your Forge profile. The [modpack](https://www.curseforge.com/minecraft/modpacks/villager-dusk-lite-modpack) is a separate installation.

## From AI decisions to rendering

| Question | Where to look |
| --- | --- |
| When can an NPC start mining? | [AutoMineGoal](src/main/java/net/mcreator/buxin/ai/AutoMineGoal.java) checks cooldown and time of day before searching for a block. |
| How does combat interact with inventory? | Compare [InventoryManagerGoal](src/main/java/net/mcreator/buxin/ai/InventoryManagerGoal.java) with the [entity and weapon update](https://github.com/villager-dusk/villager-dusk-lite/commit/54728f6834602592e5e329b4d8a33587efd0e2ef) in [NullEntity](src/main/java/net/mcreator/buxin/entity/e_null/NullEntity.java). |
| What bounds the work for each arrow? | [TrailRenderer](src/main/java/net/mcreator/buxin/client/arrow_trail/TrailRenderer.java) keeps at most 20 positions per moving trail and retires faded sessions. This bounds history per trail, while the number of active arrows still matters. |

## Distribution snapshot

The [CurseForge file list](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/all) separates the Forge 1.20.1 releases from the 1.19.2 line. On December 23, 2026 it showed the following counters.

| Minecraft 1.20.1 file | Published | Downloads | Relationship to this tree |
| --- | --- | ---: | --- |
| [3.3.9](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/8544362) | July 31, 2026 | 4.2K | Newer than the checked-in version label |
| 3.3.8 | June 28, 2026 | 774 | Same version label, binary correspondence unverified |

These files are included in the **7.2K** mod downloads across versions. The [author catalog](https://www.curseforge.com/members/PlayedMinecraftFor114514min/projects) lists **5.2K** downloads for the separate modpack and **70.1K** across **21 projects**, including both the mod and modpack. These counters cannot establish unique players or downloads of a specific Git commit.

## Project Impact & Community Adoption

<details>
<summary>Earlier distribution figures and cloud saves · December 11, 2026</summary>

### Historical download counters

I report the following platform download counters as of **December 11, 2026**. They measure downloads, not unique users or verified active installations. I retain rounded figures as displayed by each source.

| Scope | Public figure | Source and interpretation |
| --- | --- | --- |
| Villager Dusk Lite mod | **6,697 downloads** | [CurseForge project](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite). Includes published Minecraft 1.19.2 and 1.20.1 files; this is not a count of downloads of this source revision or solely of the open-source version. |
| Related Villager Dusk Lite modpack | **4,934 downloads** | [CurseForge modpack](https://www.curseforge.com/minecraft/modpacks/villager-dusk-lite-modpack). A separate distribution containing multiple mods; reported separately from the mod. |
| Related Villager Dusk / 烦村黄昏 modpack | **approximately 23,000 downloads** | [BBSMC project](https://bbsmc.net/modpack/villager-dusk). The page displays “2.3万”; this is a Minecraft 1.19.2 modpack listed as All Rights Reserved / no license, not this repository's 1.20.1 source distribution. |
| My broader CurseForge portfolio | **approximately 66.8K downloads** | [PlayedMinecraftFor114514min's projects](https://www.curseforge.com/members/PlayedMinecraftFor114514min/projects). Account-level total across multiple projects and licenses; not attributable to this repository alone. |

I **do not add these figures together**: my portfolio total already includes individual projects, and modpack and mod downloads can overlap. I have not established a reliable all-platform total or an open-source-version-only download total.

### Quark channel saves (转存)

My Wangpantui (网盘推) dashboard screenshots record **1,352 cloud-save events (转存)** for the related **Villager Dusk modpacks**, from **September 28 to December 11, 2026**: **553 mobile saves** and **799 PC saves**. Of these, 1,329 appear in completed weekly records marked approved; the remaining 23 appear in the current, incomplete week marked pending settlement.

A cloud save (转存) means saving shared content into a recipient's cloud drive. These counters provide additional evidence of modpack distribution, but do not establish completed downloads to a device or a deduplicated user count. I report them separately from public download counters and do not attribute them to downloads of this source repository. I provide this evidence from my account dashboard; the counters are not available on a publicly queryable statistics page.

On December 11, 2026, I generated a list of 100 modpack share links to make different packages and versions easier to access. These newly generated links form a distribution inventory; they do not provide a per-link record of the historical saves above.

</details>

### Community reach

My community consists primarily of players, many without programming experience, so few participate through GitHub Stars or Issues. Those signals give only a partial view of my audience. I report distribution counters above with their scope and limitations, and I plan to document dated community reports, release notes, and verified fixes. I do not take the absence of GitHub activity as evidence of satisfaction or reliability.

- The [BBSMC modpack](https://bbsmc.net/modpack/villager-dusk) has **203 project followers**, as checked on December 11, 2026. Followers are separate from downloads and are not unique-user adoption evidence.
- I share project demonstrations on [Bilibili](https://space.bilibili.com/1015730693), also linked from my [project website](https://villager-dusk.github.io/). The public profile displayed approximately 48,000 followers on December 23, 2026. This is channel-wide audience reach.

### Player-created videos

I casually picked a few player videos to link below. They show examples from the wider Villager Dusk project family; there are many more community videos beyond this short list.

- [Villager Dusk Lite — 烦村黄昏Lite版](https://www.bilibili.com/video/BV1wxKm6WEZS/)
- [Survival speedrun — 我的世界烦村黄昏 生存速通 上](https://www.bilibili.com/video/BV1PeZKBqExR/)
- [Multiplayer survival, episode 1 — 烦村黄昏多人生存(第一期)](https://www.bilibili.com/video/BV1ENTXzLEib/)
- [Weapon ability test — 测试个烦村黄昏武器能力](https://www.bilibili.com/video/BV1fwWczVEWk/)
- [Combat demonstration — 烦村黄昏战斗演示](https://www.bilibili.com/video/BV15y6iB8Eaq/)

### Maintenance and technical contributions

I began posting development updates for Villager Dusk on **March 24, 2024**, before this GitHub source history. My account screenshot records that earliest entry, which is currently private. My publicly accessible development and release milestones include:

- **March 26, 2024:** [early entity and weapon development log](https://www.bilibili.com/video/BV1uC411b7WS/).
- **March 30, 2024:** [effects update and bug-fix announcement](https://www.bilibili.com/video/BV1c1421U7sA/).
- **April 4, 2024:** [Villager Dusk 1.0 modpack release announcement](https://www.bilibili.com/video/BV1j1421S7CD/).
- **August 16, 2024:** [2.0 modpack release announcement](https://www.bilibili.com/video/BV17Ke3eME7F/).
- **July 26, 2025:** [3.0 release announcement](https://www.bilibili.com/video/BV1S98pzzEB9/).
- **January 24, 2026:** [download, installation, and gameplay tutorial](https://www.bilibili.com/video/BV1sSzkB4EcV/).
- **June 8, 2026:** [3.5.9 release announcement](https://www.bilibili.com/video/BV1DZET6HEjS/).
- **June 27, 2026:** [3.6.0 release announcement](https://www.bilibili.com/video/BV1XW7E6nE8X/).
- **July 21, 2026:** [3.6.1 release announcement](https://www.bilibili.com/video/BV1zqKb6wE9B/).
- **August 31, 2026:** [3.6.2 release announcement](https://www.bilibili.com/video/BV1AUt86FEKR/).
- **September 22, 2026:** [3.6.3 release announcement](https://www.bilibili.com/video/BV1UchE6VE5q/).
- **October 7, 2026:** [3.6.4 release announcement](https://www.bilibili.com/video/BV1JSHC65E3P/).
- **October 25, 2026:** [3.6.5 release announcement](https://www.bilibili.com/video/BV1KWH56zEch/).
- **November 3, 2026:** [minigame-server development update](https://www.bilibili.com/video/BV1FV4G6TEzV/).
- **November 8, 2026:** [server demonstration and player access/support instructions](https://www.bilibili.com/video/BV1hLW76bEBH/).
- **November 22, 2026:** [3.6.7 release and mob-combat showcase — 烦村黄昏生物斗蛐蛐(2)](https://www.bilibili.com/video/BV1Ecy7zrEvB/), explicitly identified as the 3.6.7 release video in its public description.

I have collected the [development timeline and 54 individually checked public videos](docs/maintenance-history.md), covering my development logs, updates, hotfixes, tutorials, releases, and server development through November 22, 2026. These are 54 video records, not 54 distinct releases. They document my work on the wider project; I do not claim that this source revision or its current license existed in 2024. My account-search screenshots show 85 matching videos, including releases, development demonstrations, tutorials, gameplay, and private entries. That is not a count of distinct releases or third-party player videos.

My public maintenance records include code changes under **villager-dusk** and separately published releases:

- **July 6, 2026:** [Forge 1.20.1 source update](https://github.com/villager-dusk/villager-dusk-lite/commit/572c50681d0da2d171c714119435e754ffd44ec0), recorded as “For minecraft 1.20.1forge”.
- **July 22, 2026 UTC:** [NullEntity.java update](https://github.com/villager-dusk/villager-dusk-lite/commit/54728f6834602592e5e329b4d8a33587efd0e2ef), covering entity behavior and weapon-management code. This records my implementation work; I do not claim that every change has been validated in game.
- **July 31, 2026:** the [CurseForge file history](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/all) lists 3.3.9 releases for Minecraft 1.19.2 and 1.20.1.

My latest gameplay-code update in the [public history](https://github.com/villager-dusk/villager-dusk-lite/commits/main/) is dated July 22, 2026 UTC; the later documentation and license-label changes are separate. I updated the related [BBSMC modpack](https://bbsmc.net/modpack/villager-dusk) on November 25, 2026, which records distribution maintenance rather than a new code commit here. The checked-in mod metadata says 3.3.8, so I do not present this source tree as a verified match for the published 3.3.9 binaries.

My GitHub source updates have been infrequent because, in my experience, very few players visit the repository to read the source code of the mods in my modpack. Most of my community is interested in playing the project, so I have focused my effort on player-facing development and releases rather than regularly synchronizing this public source repository.

I share this source so Minecraft developers can study concrete examples of custom combat entities, weapon behavior, and visual-effect integration. The evidence above shows community interest in my project family; I do not present it as proof that other open-source projects depend on this repository.

See my [maintenance plans and Codex support request](docs/support-plans.md) for proposed work.

## Source, releases, and licensing

- I publish this repository under **GNU Affero General Public License, version 3 (AGPL-3.0-only)**. I have kept the existing [LICENSE](LICENSE) text and aligned the [mod metadata](src/main/resources/META-INF/mods.toml) and [Gradle license property](gradle.properties) with it. Third-party components and assets retain their original licenses; I do not relicense them through this project-level statement.
- The [CurseForge license notice](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/license) states that the **1.19.2 version is ARR** and the **1.20.1 version is GNU**. The general project label is “Custom License”.
- I have aligned this repository's license labels with its existing license. I have not changed notices on external platforms or the terms of separately distributed historical versions and modpacks.
- My checked-in Forge 1.20.1 / Java 17 setup is in [build.gradle](build.gradle). I do not claim a verified clean build or equivalence to release binaries from this documentation update.

## Feedback and contributions

Please send me reproducible source-related reports through [GitHub Issues](https://github.com/villager-dusk/villager-dusk-lite/issues). Include the Minecraft and Forge versions, the exact mod version, reproduction steps, and relevant logs. Describe proposed changes before a large contribution, and preserve existing license and attribution notices.
