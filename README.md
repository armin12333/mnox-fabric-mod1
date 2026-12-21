# Verity: Night Stalker

Fabric 1.21.4 mod: Verity appears at each dimension's world spawn, stays approachable during the day, and transforms after dusk into a horned, red-eyed creature. At night, it pursues nearby survival/adventure players and periodically plays the Enderman stare sound when close. It never deals damage. At dawn it returns to its daytime form; right-click it with an empty hand to receive a Turkish greeting.

## Requirements

- Minecraft 1.21.4
- Java 21
- Fabric Loader
- Fabric API

Install the mod and Fabric API on both the server and every client.

Build locally with `./gradlew build`; the remapped mod jar is written to `build/libs/`. GitHub Actions also builds the jar on pushes to `main` and uploads it as the `verity-night-1.0.0` workflow artifact.
