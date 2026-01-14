package com.notchapple.ironchests_tweaks;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IronChestsTweaksClient implements ClientModInitializer {
    public static final String MOD_ID = "ironchests_tweaks";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        boolean ironChestsLoaded = FabricLoader.getInstance().isModLoaded("ironchest");
        boolean mouseTweaksLoaded = FabricLoader.getInstance().isModLoaded("mousetweaks");
        boolean invEssentialsLoaded = FabricLoader.getInstance().isModLoaded("inventoryessentials");

        LOGGER.info("=== Iron Chests Tweaks Initialized ===");
        LOGGER.info("Iron Chests: " + (ironChestsLoaded ? "FOUND" : "MISSING"));
        LOGGER.info("Mouse Tweaks: " + (mouseTweaksLoaded ? "FOUND" : "MISSING"));
        LOGGER.info("Inventory Essentials: " + (invEssentialsLoaded ? "FOUND" : "MISSING"));

        if (ironChestsLoaded) {
            // Register screen event handler
            ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
                if (screen instanceof HandledScreen) {
                    String className = screen.getClass().getName();
                    LOGGER.info("Screen opened: " + className);

                    if (className.contains("ironchest") || className.contains("CottonInventory")) {
                        LOGGER.info("Detected Iron Chest screen!");
                        IronChestsCompat.registerForScreen(screen);
                    }
                }
            });

            LOGGER.info("Iron Chests compatibility registered!");
        }
    }
}