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

## Optional analytics

Analytics are **off by default**. Open **Options → Yori3o** in Minecraft to enable or disable them for all participating yori3o mods in this game directory. Only the client sends data, once per session across the installed mods.

If enabled, yori3o.com receives random installation and session IDs, the launch time, Minecraft and loader versions, the IDs and versions of supported yori3o mods, game language, session length and time with a world loaded. The report excludes hardware identifiers, account names, server addresses and other mods. Session details expire after 30 days and activity days after 61 days.

Turning analytics off clears queued sessions and keeps your local deletion credentials. **Delete my data** also requests removal of your session and activity records. The request retries after reconnecting or restarting the game. A hash of the old installation ID blocks late requests for eight days. Totals without installation IDs remain.

Do not share or distribute the `config/yori3o-telemetry` directory. It contains private deletion credentials, queued events and your consent setting.
