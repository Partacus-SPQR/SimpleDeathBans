# Build Setup Instructions

## Prerequisites

1. **Java 25 JDK** for Minecraft 26.x and **Java 21 JDK** for the older 1.21.x targets.
2. **Gradle** - Either installed globally or use the wrapper

## Multi-Version Build System

This project uses **Stonecutter** for multi-version builds, supporting:
- Minecraft 1.21.9
- Minecraft 1.21.10
- Minecraft 1.21.11
- Minecraft 26.1, 26.2, 26.3 and 26.4

### Project Structure
```
SimpleDeathBans/
├── src/main/           # Shared source code
├── versions/
│   ├── 1.21.9/gradle.properties
│   ├── 1.21.10/gradle.properties
│   ├── 1.21.11/gradle.properties
│   └── 26.1/ … 26.4/    # Each has its own gradle.properties
├── build.gradle.kts
├── settings.gradle.kts
└── stonecutter.gradle.kts
```

## Building the Mod

### Build All Versions
```bash
# Windows
.\gradlew build

# Linux/Mac  
./gradlew build
```

This builds JARs for all supported versions.

### Build Specific Version
```bash
.\gradlew :1.21.11:build
.\gradlew :1.21.10:build
.\gradlew :1.21.9:build
```

### Collect All Builds
```bash
.\gradlew buildAndCollect
```
Outputs all JARs to `build/libs/<mod-version>/`

## Running in Development

```bash
# Start a Minecraft 26.4 development client
.\gradlew :26.4:runClient

# Start Minecraft server
.\gradlew :26.4:runServer
```

### Switching Active Development Version
Use the Gradle tasks:
- `"Set active project to 1.21.9"`
- `"Set active project to 1.21.10"`
- `"Set active project to 1.21.11"`

Or edit `stonecutter.gradle.kts`:
```kotlin
stonecutter active "1.21.9"  // Change this line
```

## Output

Each target writes its JARs to `versions/<minecraft-version>/build/libs/`. The installable JAR has the form `simpledeathbans-<mod-version>+<minecraft-version>.jar`.

## Setting Up Gradle Wrapper

If the Gradle wrapper jar is missing, you have two options:

### Option 1: Download from another Fabric mod
Copy the `gradle/wrapper/gradle-wrapper.jar` file from any existing Fabric mod project.

### Option 2: Install Gradle and generate wrapper
```bash
# If you have Gradle installed globally:
gradle wrapper --gradle-version 9.2.1

# Or download Gradle from https://gradle.org/releases/
```

### Option 3: Use Fabric Example Mod
1. Download the Fabric Example Mod from: https://github.com/FabricMC/fabric-example-mod
2. Copy the `gradle/wrapper/gradle-wrapper.jar` to this project's `gradle/wrapper/` folder

## Building the Mod

Once the Gradle wrapper is set up:

```bash
# Windows
.\gradlew build

# Linux/Mac
./gradlew build
```

## Running in Development

```bash
# Start Minecraft client with the mod
.\gradlew runClient

# Start Minecraft server with the mod
.\gradlew :26.4:runServer
```

## Output

The built jar will be located at:
`build/libs/simpledeathbans-1.0.0.jar`

## Texture Required

Don't forget to create the resurrection totem texture!
See: `src/main/resources/assets/simpledeathbans/textures/item/TEXTURE_README.md`
