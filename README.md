# Iron Chests Tweaks Compat

A Fabric mod that adds sorting functionality to Iron Chests by making them compatible with Inventory Essentials and Mouse Tweaks.

## Features

- ✨ **Middle-click to sort** Iron Chests inventory
- 📦 **Automatic stack consolidation** - combines partial stacks of the same item
- 🔤 **Alphabetical sorting** - organizes items by name
- 🎯 **Client-side only** - works on servers without server-side installation

## Installation

1. Install [Fabric Loader](https://fabricmc.net/)
2. Download and install [Fabric API](https://modrinth.com/mod/fabric-api)
3. Install Iron Chests, Mouse Tweaks, and Inventory Essentials
4. Download this mod and place it in your `mods` folder

## Requirements

- **Minecraft**: 1.20.1
- **Fabric Loader**: 0.14.0+
- **Fabric API**: Latest version
- **Iron Chests**: 2.0.2+
- **Mouse Tweaks** (optional): For enhanced mouse controls
- **Inventory Essentials** (optional): For additional inventory features

## Usage

1. Open any Iron Chest
2. **Middle-click** anywhere in the chest inventory
3. Items will automatically:
   - Consolidate into full stacks
   - Sort alphabetically by item type
   - Move empty slots to the end

## Building from Source
```bash
# Clone the repository
git clone https://github.com/FugginBeenus/Iron-Chests-Tweaks-Compat.git
cd Iron-Chests-Tweaks-Compat

# Build with Gradle
gradle wrapper --gradle-version 8.6
./gradlew clean build

# The compiled mod will be in build/libs/
```

## How It Works

This mod uses client-side slot manipulation to sort Iron Chests:
1. Detects when an Iron Chest screen opens
2. Registers a middle-click event handler
3. Consolidates stackable items by merging partial stacks
4. Sorts items using bubble sort based on item registry names
5. Uses standard Minecraft slot click operations (same as manual clicking)

No mixins or server-side modifications required!

## Compatibility

- ✅ Works on vanilla servers (client-side only)
- ✅ Compatible with most modpacks
- ⚠️ May be rate-limited on servers with strict anti-cheat

## License

MIT License - Free to use, modify, and distribute

## Credits

Created for the Notch Apple Server modpack
