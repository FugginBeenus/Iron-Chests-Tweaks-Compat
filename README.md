# Iron Chests Tweaks Compat

A Fabric mod that adds sorting support to Iron Chests by making them compatible with Inventory Essentials and Mouse Tweaks.

## Features

- Middle-click to sort any Iron Chest inventory
- Consolidates partial stacks of the same item
- Sorts alphabetically by item registry name
- Client-side only — no server installation needed

## Requirements

- Minecraft 1.20.1
- Fabric Loader 0.14.0+
- Fabric API
- Iron Chests 2.0.2+
- Mouse Tweaks (optional)
- Inventory Essentials (optional)

## Installation

1. Install [Fabric Loader](https://fabricmc.net/) and [Fabric API](https://modrinth.com/mod/fabric-api)
2. Install Iron Chests, and optionally Mouse Tweaks and Inventory Essentials
3. Drop this mod into your `mods` folder

## Usage

Open any Iron Chest and middle-click anywhere in the inventory. It will consolidate partial stacks, sort items alphabetically, and push empty slots to the end.

## How It Works

The mod registers a middle-click handler that fires when an Iron Chest screen is open. It merges partial stacks, sorts slots by item registry name, then repositions everything using standard Minecraft slot click operations — no mixins or server-side changes required.

## Building from Source
```bash
git clone https://github.com/FugginBeenus/Iron-Chests-Tweaks-Compat.git
cd Iron-Chests-Tweaks-Compat
gradle wrapper --gradle-version 8.6
./gradlew clean build
```

Output will be in `build/libs/`.

## Compatibility

Works on vanilla servers since everything runs client-side. Compatible with most modpacks, though servers with aggressive anti-cheat may rate-limit the slot operations.

## License

MIT — do whatever you want with it.

## Credits

Made for the Notch Apple Server modpack.
