# FIX VISUALS — source starter

Target: Minecraft 1.21.11 / Fabric / Java 21.

## Current contents
- Fresh Fabric client project (no old 120 MB source archive used).
- Right Shift opens a first-pass FIX VISUALS screen.
- Left navigation: Visuals, Movement, Player, Cosmetics, Settings.
- Profile footer reads the active Minecraft account name and shows FIX VISUALS below it.
- Initial dark, monochrome GUI layout.
- Visuals feature cards are currently UI placeholders.
- Settings contains a visual Black/White selector prototype.

## Important status
This is an initial source scaffold, not the finished client promised in the design discussion.
The Black/White selector is currently UI state only; it is not yet a complete global theme system.
The following still need implementation and in-game testing: true background blur, persistent config,
cosmetics/wing rendering, ViewModel transforms, all Swing Animation modes, Block Overlay,
Full Bright, seasonal Atmosphere, functional HUD/Watermark (live FPS + ping), particles,
and hover descriptions for every feature.

No anti-cheat bypass, combat automation, or unfair combat modules are included.

## Build
Use JDK 21 and Gradle. Open this folder in IntelliJ IDEA and run:
`gradle build`

The first build downloads Minecraft and Fabric dependencies. The build has not been run in
this environment, so compatibility must be confirmed by building and launching the client.
