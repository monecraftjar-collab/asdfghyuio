# Darger (Fabric 1.21.4)

Starter repository for a Java 21 / Fabric 1.21.4 mod.

## Build locally

Install JDK 21 and Gradle 8.12, then run:

```bash
gradle build
```

The mod JAR will be in `build/libs/`.

## Build on GitHub

1. Create an empty GitHub repository named `Darger`.
2. Extract the ZIP contents directly into the repository root (build.gradle and settings.gradle must be at the top level).
3. Commit and push to `main` (or `master`).
4. Open **Actions → Build Darger**. The workflow builds the mod and uploads `build/libs/*.jar` as an artifact.
5. Download the artifact from the completed workflow run.

## Darger Core

The starter registers `darger:darger_core`. The included loot table is a resource template for the future house chest. The loot table does not generate a house by itself.

## House structure NBT

Create the house in a Minecraft 1.21.4 world using a Structure Block, save it as `darger_house`, then copy the resulting file to:

`src/main/resources/data/darger/structure/darger_house.nbt`

A valid `.nbt` structure file is intentionally not fabricated in this starter ZIP. Add the matching worldgen structure / structure-set JSON and biome placement configuration when the house template is ready.

## Scope of this ZIP

This is a **buildable project foundation**, not the complete feature implementation described in the original specification. It currently registers the core item and client keybindings and includes the GitHub Actions build workflow and a chest loot-table template. Quest persistence, server payload handlers, powers, quest GUI, house worldgen placement, and wolf model rendering still need implementation and testing on a Fabric 1.21.4 server.
