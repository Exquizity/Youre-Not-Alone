# You're Not Alone

A Minecraft horror mod built on NeoForge for Minecraft 1.21.1.

Something is out there. You are not alone.

## Requirements

- JDK 21 (the Gradle build uses a Java 21 toolchain)
- Git

## Development

Clone the repository and open it in IntelliJ IDEA or Eclipse.

Common commands (Windows):

```powershell
.\gradlew build          # Build the mod jar
.\gradlew runClient      # Launch the game with the mod
.\gradlew runServer      # Launch a dedicated server
.\gradlew runData        # Run data generation
```

On macOS/Linux, use `./gradlew` instead. Built jars are written to `build/libs/`.

## Project layout

- `src/main/java/com/yourenotalone/` — mod source
  - `YoureNotAlone.java` — main mod class and registries
  - `Config.java` — common config
- `src/main/resources/META-INF/neoforge.mods.toml` — mod metadata
- `src/main/resources/assets/yourenotalone/` — assets and translations
- `gradle.properties` — Minecraft/NeoForge versions and mod metadata

## Mod metadata

- Mod ID: `yourenotalone`
- Display name: You're Not Alone
- Version: `0.1.0`
- Group: `com.yourenotalone`
- Minecraft: `1.21.1`
- NeoForge: `21.1.176`
- License: All Rights Reserved

Update these values in `gradle.properties`. If you change the mod ID, also update the package and class names to match.

## License

All Rights Reserved. The included NeoForge MDK template files remain under their original template license; see `TEMPLATE_LICENSE.txt`.

This project is not affiliated with Mojang Studios or Microsoft.
