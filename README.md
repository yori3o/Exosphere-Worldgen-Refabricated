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

This mod bundles Yori3o's Telemetry. Basic analytics are **on by default** for new profiles. Open the mod's settings in Mod Menu (Fabric) or Mods (Forge or NeoForge) and choose Off to opt out. The same setting applies to all participating Yori3o mods in this profile. No separate library download is required.

When enabled, the client sends one session to yori3o.com per launch, shared across supported mods in the same game directory. The report includes random installation and session IDs, launch time, Minecraft and loader versions, game language, supported yori3o projects and versions, total session length and time in worlds. No hardware ID, account name, other mods, world name or server address is included. When no supported mods are installed, the report lists only yo_telemetry. The server requires at least one project ID.

The installation UUID is generated at random for this profile, stored locally and sent over HTTPS as sender_uuid. The server stores its digest. The deletion secret is sent only to delete data.

Extended mode adds only the region code from the system locale at session start. Switching from Basic to Extended mid-session applies to the next session. Switching back stops region uploads, including queued retries. The mode is stored in config/yori3o-telemetry/mode.txt (off, basic or extended). Set it to off before launch to prevent collection. Older opt-in.txt and enabled.txt preferences are migrated on first use. Checkpoints are written locally every minute. Undelivered sessions are retried on later launches. Disabling clears queued sessions and keeps the deletion credentials. Confirming deletion turns off collection and queues a request that retries after network failure, including after a restart. A new opt-in after deletion creates a fresh identity. Keep the directory until deletion is confirmed and never share it with a modpack or bug report.

Session details expire after 30 days and activity days after 61 days. Deletion removes these records. A hash of the old ID prevents late uploads for eight days. Totals without identifiers remain.
