# Build and contribute to Villager Dusk Lite

## Play a release

Create a new Minecraft 1.20.1 Forge profile with Java 17. Select a matching [published file](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/files/all), install its listed dependencies and place the JAR in the profile’s `mods/` directory. Start the client and check the Mods screen for the expected version. Test in a disposable world before loading a save. Keep 1.19.2 files in another profile.

## Compatibility

| Target | Scope |
| --- | --- |
| Minecraft 1.20.1 · Forge · Java 17 | Target of the public source. Report the exact Forge build and dependency versions. |
| Minecraft 1.19.2 | Separate [release and license line](https://www.curseforge.com/minecraft/mc-mods/villager-dusk-lite/license). Keep its saves and dependencies separate. |
| Fabric, NeoForge and other versions | Compatibility has not been established for this tree. |
| Modpacks and servers | Reproduce in a minimal profile where possible. Record any configuration or client/server differences. |

GitHub source archives are for development. A matching version label alone cannot establish that a downloaded JAR came from a specific commit.

## Work on the public source

Clone [this repository](https://github.com/villager-dusk/villager-dusk-lite), enter its root and set `JAVA_HOME` to a JDK 17 installation. Run the wrapper from that directory. It selects Gradle 7.5 and checks the downloaded distribution against [the pinned SHA-256](gradle/wrapper/gradle-wrapper.properties). No system Gradle installation is required.

| Task | Windows PowerShell | Linux or macOS |
| --- | --- | --- |
| Check the Gradle and Java versions | `.\gradlew.bat --version` | `./gradlew --version` |
| Check compilation | `.\gradlew.bat compileJava --stacktrace` | `./gradlew compileJava --stacktrace` |
| Launch a development client | `.\gradlew.bat runClient` | `./gradlew runClient` |
| Build locally | `.\gradlew.bat build` | `./gradlew build` |

The first build needs network access for Gradle, plugins and mod dependencies. An offline cache may contain the wrapper but lack Forge libraries. If resolution fails, include the first unresolved dependency and repository in your report.

[build.gradle](build.gradle) reads the Minecraft and Forge versions from [gradle.properties](gradle.properties), currently **1.20.1 / 47.4.10**. The active CurseMaven dependencies are Epic Fight 20.9.7 (6145747), GeckoLib 4.8.3 (7553267) and Indestructible 20.9.7 (6451998). Ignore the commented 1.19.2 examples.

For a clean rebuild, run `.\gradlew.bat clean build` on Windows or `./gradlew clean build` on Linux or macOS. ForgeGradle prepares the Minecraft dependency before tasks start. A combined clean and compile keeps that dependency in `build/fg_cache/`. Run `clean` separately to clear the cache too.

The main output for this revision is `build/libs/buxin-3.3.8.jar`. Use a separate profile for testing and record the Java, Gradle and Forge versions. Keep the `-slim` variant out of the same profile to avoid loading the mod twice.

## Report or propose a change

For sensitive concerns use [private reporting](SECURITY.md). For ordinary problems, [open a bug report](https://github.com/villager-dusk/villager-dusk-lite/issues/new?template=bug_report.md) in English or Chinese. I review reports as time permits, without a fixed response or release schedule. Add new evidence to the existing thread if the same problem has already been reported.

Search [issues](https://github.com/villager-dusk/villager-dusk-lite/issues) first. Include your source SHA or exact release filename, loader, dependencies, client or server, expected behavior and shortest reproduction. Remove account details, server addresses and local paths from logs.

- **AI and equipment** — describe the target, held items and inventory before and after a switch. Check reconnect and world reload.
- **Rendering** — include GPU, driver, shaders and matching camera screenshots. For timings keep the resolution, entity count, save, warm-up and sampling window fixed.
- **Multiplayer** — record what the server and each client observed. Mark single-player-only checks explicitly.

Discuss broad changes first. Keep pull requests focused, identify the affected classes and list commands, results and untested cases. Preserve attribution and exclude third-party binaries, personal saves and IDE settings. See the [source license](LICENSE).
