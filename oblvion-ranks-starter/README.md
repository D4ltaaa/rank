# OBLVION Ranks & Nicknames — starter project

Target: Minecraft Java 26.3, Fabric, server-side prototype.

## Commands in this prototype
- `/obmyrank` — view your current rank (defaults to Member)
- `/obranklist` — list rank names
- `/obnick <name>` — set overhead display name (does **not** change account username or chat/tab name)
- `/obnick reset` — clear the overhead nickname
- `/obrank <player> <rank>` — set a rank for an online player; requires permission level 2

Ranks supported: Owner, YouTuber, Content Creator, Admin, Moderator, VIP, Member.

## Prototype limitations
Ranks and nicknames are stored only in memory and reset when the server restarts. Rank prefixes are not yet wired into chat/tab-list formatting. This is a starter build, not a tested release JAR.

## Build on Windows
1. Install a JDK 25.
2. Install Gradle 9.6 and make sure `java` and `gradle` work in Command Prompt.
3. Double-click `build-windows.bat`.
4. If successful, the JAR will appear in `build/libs/`.

Current project versions: Minecraft 26.3, Fabric Loader 0.20.1, Fabric API 0.166.0+26.3, Fabric Loom 1.19-SNAPSHOT. Fabric version recommendations can change; verify against the Fabric Develop page if dependency resolution fails.
