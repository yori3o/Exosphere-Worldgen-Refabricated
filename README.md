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

## Usage analytics

Client analytics are **on by default**. Open the mod's settings in Mod Menu (Fabric) or the Mods list (Forge or NeoForge). In the client options, turn off **Send usage statistics** under **yori3o analytics** and save. This affects all participating yori3o mods in this game directory. You can also set `config/yori3o-telemetry/enabled.txt` to `false` before starting Minecraft. Install YetAnotherConfigLib (YACL) to use the in-game controls.

Only yori3o receives reports at yori3o.com. Reports include random installation and session IDs, launch time, Minecraft and loader versions, supported yori3o mods and versions, game language, session length and time in worlds. They exclude hardware identifiers, account names, server addresses and other mods. Session details expire after 30 days and activity days after 61 days.

Turning off analytics clears queued sessions and keeps your local deletion credentials. **Delete my data** disables analytics and requests removal of your sessions and activity days. If offline, the request retries even after restarting. A hash of the old installation ID blocks late requests for eight days. Totals without installation IDs remain. Reopen the settings after deletion to enable analytics with a new ID.

Do not share or distribute the `config/yori3o-telemetry` directory. It contains private deletion credentials, queued events and your preference.
