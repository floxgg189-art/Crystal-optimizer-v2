# Crystal Recolor

Fabric project template for Minecraft 1.21.11.

What this project does:
- provides a valid Fabric mod structure
- ships the supplied crystal PNG as a texture
- uses a minimal Java initializer so it builds as a real mod jar

Notes:
- The texture is placed under the vanilla `minecraft` namespace as a demo override.
- If you want it to target another mod's crystal, replace the `minecraft` folder with that mod's namespace.
- GitHub Actions builds the jar from `.github/workflows/main.yml`.

Build:
- commit this repo to GitHub
- let Actions run `gradle build`
- download the jar from the workflow artifact or `build/libs`
