# Magic Compass Mod for Minecraft 1.21.11

## ✨ What is this?

The Magic Compass is a survival-mode enhancement mod that gives you creative-like powers without needing OP permissions or switching to creative mode!

## 🎮 How to Use

1. **Starting Out**: When you join a world (or respawn), you'll automatically receive a special Magic Compass
2. **Opening the GUI**: Right-click while holding the Magic Compass to open the powers menu
3. **Toggling Powers**: Click on any ability icon to enable/disable it

## 🔮 Available Powers

- **Flight Mode** 🪶 - Fly in survival! Double-tap space to start flying
- **Creative Menu** 🎨 - Access creative inventory while in survival
- **Invulnerability** 🛡️ - Take no damage from anything
- **Instant Break** ⛏️ - Break blocks instantly with any tool

## 📦 Installation

1. Make sure you have **Fabric Loader 0.16.9+** installed
2. Place the mod JAR file (`magiccompass-1.0.0.jar`) in your `.minecraft/mods` folder
3. Launch Minecraft 1.21.11 with Fabric

## ⚙️ Technical Details

- **Minecraft Version**: 1.21.11
- **Fabric Loader**: 0.16.9
- **Fabric API**: 0.141.1+1.21.11
- **SGui Library**: 1.12.0+1.21.11 (included)

## 🛠️ Building from Source

```bash
cd my-fabric-mod
./gradlew build --no-daemon
```

The compiled JAR will be in `build/libs/magiccompass-1.0.0.jar`

## 📝 Features in Detail

### Magic Compass
- Automatically given on first world join
- Automatically given when you respawn after dying
- Cannot be destroyed (though not marked unbreakable in 1.21.11)
- Glowing enchantment effect
- Custom purple name: "Magic Compass"

### GUI
- Clean 3x9 inventory-style menu
- Visual status indicators (ON/OFF with enchantment glint)
- Click instructions in item lore
- Close button to exit

### Abilities
All abilities work in **survival mode** without requiring OP permissions:
- ✈️ **Flight**: Uses Minecraft's mayfly ability system
- 🎒 **Creative Menu**: Grants creative inventory access
- 🛡️ **Invulnerability**: Makes you immune to all damage
- ⚡ **Instant Break**: Allows instant block breaking

## 🐛 Troubleshooting

**Compass not appearing?**
- Use the `/givecompass` command (requires OP)
- Check if you already have a Magic Compass in your inventory

**Abilities not working?**
- Make sure you're right-clicking with the compass in hand
- Check that the ability is toggled ON in the GUI (should have enchantment glint)

**Mod not loading?**
- Verify Minecraft version is exactly 1.21.11
- Ensure Fabric Loader and Fabric API are installed
- Check logs for error messages

## 💡 Tips

1. The compass will reappear if you die, so you can't lose your powers
2. Toggle abilities on/off as needed - they're not permanent
3. Combine abilities for maximum effect (e.g., Flight + Invulnerability)
4. The compass doesn't stack, so you'll only ever have one

## 📄 License

This mod was created as a learning project. Feel free to modify and use for personal purposes.

## 🙏 Credits

- **Fabric API**: https://fabricmc.net/
- **SGui Library** by Patbox: https://github.com/Patbox/sgui
- **Mojang Official Mappings**: For Minecraft 1.21.11

---

**Enjoy your newfound creative powers in survival mode!** 🎉
