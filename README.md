# Exosphere Worldgen Refabricated

> [!NOTE]
> The 1.21.1 release is still on hold for playtesting. Use a new Exosphere world to check the terrain and decorations.

Choose **Exosphere** as the world type when creating a world. For a new dedicated server world, set `level-type=exosphere:islands` in `server.properties` before the first start.

## Existing worlds

Back up existing saves first. Older builds replaced the vanilla Overworld noise settings. A save that still references `minecraft:overworld` may generate ordinary terrain in new chunks. Already generated chunks keep their existing blocks. Changing the server property does not convert an existing save.

## Versions

The island preset is available for Fabric and NeoForge on 1.21.1 and 26.1 through 26.4.1. All targets include the island decorations. The feature blacklist and whitelist apply only to Exosphere decorations.

## Building

Use JDK 25 with a Java 21 toolchain installed. Run `./gradlew buildAndCollect` or `gradlew.bat buildAndCollect` on Windows. The loader-specific JARs are in `build/libs`.
