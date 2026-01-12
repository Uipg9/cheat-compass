# Minecraft 1.21.11 Fabric Mod - Setup Complete! 🎉

Your Minecraft 1.21.11 Fabric mod workspace has been successfully created and built!

## 📁 Project Location
`c:\Users\baesp\Desktop\MCMODS\my-fabric-mod`

## ✅ What's Been Set Up

### Project Structure
```
my-fabric-mod/
├── src/main/java/com/example/myfabricmod/
│   ├── MyFabricMod.java          # Main mod class
│   ├── commands/
│   │   └── ExampleCommand.java    # Example command (/example)
│   ├── managers/
│   │   └── ExampleManager.java    # Data management example
│   ├── gui/
│   │   └── ExampleGui.java        # GUI example (commented out)
│   └── util/
│       └── DataManager.java       # NBT save/load utility
└── src/main/resources/
    ├── fabric.mod.json            # Mod metadata
    └── assets/myfabricmod/
        └── lang/
            └── en_us.json         # Translations
```

### Configuration Files
- **build.gradle** - Uses Mojang Official Mappings (critical for 1.21.11!)
- **gradle.properties** - Minecraft 1.21.11 with compatible dependencies
- **fabric.mod.json** - Proper 1.21.11 version constraints

### Build Status
✅ **BUILD SUCCESSFUL** - The mod compiles without errors!

## 🚀 Next Steps

### 1. Build Your Mod
```powershell
cd "c:\Users\baesp\Desktop\MCMODS\my-fabric-mod"
.\gradlew.bat build
```

The compiled JAR will be in: `build\libs\myfabricmod-1.0.0.jar`

### 2. Test in Minecraft
1. Copy `build\libs\myfabricmod-1.0.0.jar` to your Minecraft `mods` folder
2. Launch Minecraft 1.21.11 with Fabric Loader
3. In-game, run: `/example` to test the mod

### 3. Customize Your Mod

#### Change Mod Details
Edit [gradle.properties](gradle.properties):
```properties
mod_version=1.0.0
maven_group=com.yourname        # Change this
archives_base_name=yourmodname  # Change this
```

Edit [fabric.mod.json](src/main/resources/fabric.mod.json):
```json
{
  "id": "yourmodid",              // Change this
  "name": "Your Mod Name",         // Change this
  "description": "Your description" // Change this
}
```

#### Rename Package
1. Rename folder: `src/main/java/com/example/myfabricmod` → `src/main/java/com/yourname/yourmodname`
2. Update package declarations in all `.java` files
3. Update entrypoint in `fabric.mod.json`

### 4. Add Features

The example files show you how to:
- **Commands**: See [ExampleCommand.java](src/main/java/com/example/myfabricmod/commands/ExampleCommand.java)
- **Data Management**: See [ExampleManager.java](src/main/java/com/example/myfabricmod/managers/ExampleManager.java)
- **NBT Persistence**: See [DataManager.java](src/main/java/com/example/myfabricmod/util/DataManager.java)
- **GUIs**: Uncomment SGui dependency in [build.gradle](build.gradle) and see [ExampleGui.java](src/main/java/com/example/myfabricmod/gui/ExampleGui.java)

## ⚙️ Important Configuration Details

### Minecraft 1.21.11 Specific Settings

#### 1. Mojang Official Mappings (CRITICAL!)
The build.gradle uses:
```gradle
mappings loom.officialMojangMappings()
```

**Why?** Yarn mappings for 1.21.11 are incomplete. Using Mojang Official Mappings prevents "cannot find symbol" errors with `ServerPlayer`, `Component`, and `CompoundTag`.

#### 2. Compatible Dependency Versions
```properties
minecraft_version=1.21.11
loader_version=0.16.9
fabric_version=0.102.0+1.21
```

**Note:** We use Fabric API 1.21 (not 1.21.11) because specific 1.21.11 versions may not be available yet. These versions are compatible.

#### 3. API Differences in 1.21
- `CompoundTag.getInt()` returns `Optional<Integer>` (handled in ExampleManager)
- `NbtIo` methods now require `Path` instead of `File` (handled in DataManager)
- `NbtAccounter` parameter required for `readCompressed()` (handled in DataManager)

## 🛠️ Common Commands

### Build Commands
```powershell
# Normal build
.\gradlew.bat build

# Clean and build
.\gradlew.bat clean build

# Build without daemon (if hanging)
.\gradlew.bat build --no-daemon

# Stop Gradle daemon
.\gradlew.bat --stop
```

### Project Commands
```powershell
# Generate source JARs
.\gradlew.bat sourcesJar

# Run Minecraft client (for testing)
.\gradlew.bat runClient

# Run Minecraft server (for testing)
.\gradlew.bat runServer
```

## 📚 Documentation Reference

All documentation is in the `MC_REF` folder:

1. **VERSION_NOTICE.md** - Why 1.21.11 is specific
2. **QUICK_START_GUIDE.md** - Fast setup and common patterns
3. **MINECRAFT_1.21.11_FABRIC_COMPLETE_REFERENCE.md** - Complete reference (2,552 lines!)
4. **TROUBLESHOOTING_CHEAT_SHEET.md** - Debug help

## ⚠️ Critical Rules (From Reference Docs)

### Rule #1: USE MOJANG OFFICIAL MAPPINGS
Already configured in your `build.gradle`! Don't change it to Yarn.

### Rule #2: WRAP TERNARY OPERATORS
When using ternary operators with `Component.literal()`, always wrap them:
```java
// WRONG:
Component.literal(condition ? "Yes" : "No" + " text");

// RIGHT:
Component.literal((condition ? "Yes" : "No") + " text");
```

### Rule #3: DON'T FORGET IMPORTS
Add these to most files:
```java
import java.util.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
```

## 🐛 Troubleshooting

### Build Hangs
```powershell
.\gradlew.bat --stop
.\gradlew.bat build --no-daemon
```

### "cannot find symbol" Errors
Make sure you're using Mojang Official Mappings in `build.gradle`:
```gradle
mappings loom.officialMojangMappings()
```

### Mod Doesn't Load
Check [fabric.mod.json](src/main/resources/fabric.mod.json) dependencies match your setup.

### More Issues?
See [TROUBLESHOOTING_CHEAT_SHEET.md](../MC_REF/TROUBLESHOOTING_CHEAT_SHEET.md) in the MC_REF folder.

## 📝 Example Code In This Project

### Command Example
[ExampleCommand.java](src/main/java/com/example/myfabricmod/commands/ExampleCommand.java) shows:
- Basic command registration
- Command with arguments
- Subcommands
- Sending messages to players

### Manager Example
[ExampleManager.java](src/main/java/com/example/myfabricmod/managers/ExampleManager.java) shows:
- Data storage with HashMap
- NBT save/load patterns
- Handling Optional<Integer> in 1.21 API

### Data Persistence
[DataManager.java](src/main/java/com/example/myfabricmod/util/DataManager.java) shows:
- Saving CompoundTag to disk
- Loading CompoundTag from disk
- Handling Path API in 1.21

## 🎯 Quick Start Summary

1. **Customize** - Edit mod details in `gradle.properties` and `fabric.mod.json`
2. **Develop** - Add features using the example files as templates
3. **Build** - Run `.\gradlew.bat build`
4. **Test** - Copy JAR to Minecraft mods folder and launch
5. **Iterate** - Make changes and rebuild

## 🔗 Useful Links

- Fabric Documentation: https://fabricmc.net/wiki/
- Fabric API Javadocs: https://maven.fabricmc.net/docs/
- Minecraft Wiki: https://minecraft.wiki/

## ✨ Happy Modding!

You now have a fully functional Minecraft 1.21.11 Fabric mod workspace with:
- ✅ Proper project structure
- ✅ Correct 1.21.11 configuration
- ✅ Example code for commands, data management, and NBT
- ✅ Successful build verification
- ✅ Comprehensive documentation

Start customizing and building your mod! 🚀
