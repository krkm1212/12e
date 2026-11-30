# _f20
Client-side Fabric mod for Minecraft 1.21.11.

## Features
- Press **H** to open the online player list.
- Select a player to inspect equipment synchronized to your client: helmet, chestplate, leggings, boots, main hand and off hand.

## Limitation
On ordinary multiplayer servers, a client mod cannot retrieve another player's private inventory unless the server explicitly sends that data or provides an authorized API. This mod only displays equipment already synchronized to the client. It does not bypass permissions or anti-cheat and does not take items.

## Build
Requires Java 21 and Gradle. Run `gradle build`. The remapped mod JAR is generated in `build/libs/`. GitHub Actions builds it on every push to `main`.
