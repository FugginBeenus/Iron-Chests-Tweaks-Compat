package com.notchapple.ironchests_tweaks;

import io.github.cottonmc.cotton.gui.client.CottonInventoryScreen;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

import java.util.*;

public class IronChestsCompat {

    public static void registerForScreen(Screen screen) {
        if (!(screen instanceof CottonInventoryScreen)) return;

        if (screen instanceof HandledScreen) {
            ScreenMouseEvents.afterMouseClick(screen).register((scr, mouseX, mouseY, button) -> {
                if (button == 2 && scr instanceof HandledScreen) {
                    sortAndConsolidate((HandledScreen<?>) scr);
                }
            });
        }
    }

    private static void sortAndConsolidate(HandledScreen<?> screen) {
        try {
            ScreenHandler handler = screen.getScreenHandler();
            MinecraftClient client = MinecraftClient.getInstance();
            ClientPlayerEntity player = client.player;
            if (player == null) return;

            List<Slot> chestSlots = new ArrayList<>();
            for (Slot slot : handler.slots) {
                if (slot.inventory != player.getInventory()) {
                    chestSlots.add(slot);
                }
            }

            IronChestsTweaksClient.LOGGER.info("Consolidating and sorting " + chestSlots.size() + " slots");

            // Step 1: Consolidate stacks of same item
            for (int i = 0; i < chestSlots.size(); i++) {
                Slot slot1 = chestSlots.get(i);
                ItemStack stack1 = slot1.getStack();

                if (stack1.isEmpty() || stack1.getCount() >= stack1.getMaxCount()) continue;

                // Find other stacks of same item
                for (int j = i + 1; j < chestSlots.size(); j++) {
                    Slot slot2 = chestSlots.get(j);
                    ItemStack stack2 = slot2.getStack();

                    if (stack2.isEmpty()) continue;
                    if (!ItemStack.canCombine(stack1, stack2)) continue;

                    // Combine: pick up slot2, click slot1 to merge
                    client.interactionManager.clickSlot(handler.syncId, slot2.id, 0, SlotActionType.PICKUP, player);
                    client.interactionManager.clickSlot(handler.syncId, slot1.id, 0, SlotActionType.PICKUP, player);

                    // If cursor still has items, put them back
                    if (!handler.getCursorStack().isEmpty()) {
                        client.interactionManager.clickSlot(handler.syncId, slot2.id, 0, SlotActionType.PICKUP, player);
                    }

                    // Refresh after merge
                    stack1 = slot1.getStack();
                    if (stack1.getCount() >= stack1.getMaxCount()) break;
                }
            }

            // Step 2: Bubble sort to organize by item type
            boolean swapped;
            do {
                swapped = false;
                for (int i = 0; i < chestSlots.size() - 1; i++) {
                    Slot slot1 = chestSlots.get(i);
                    Slot slot2 = chestSlots.get(i + 1);

                    ItemStack stack1 = slot1.getStack();
                    ItemStack stack2 = slot2.getStack();

                    // Move empty slots to end
                    if (stack1.isEmpty() && !stack2.isEmpty()) {
                        swapSlots(handler, slot1, slot2, client, player);
                        swapped = true;
                        continue;
                    }

                    // Sort by item name
                    if (!stack1.isEmpty() && !stack2.isEmpty()) {
                        String name1 = stack1.getItem().toString();
                        String name2 = stack2.getItem().toString();

                        if (name1.compareTo(name2) > 0) {
                            swapSlots(handler, slot1, slot2, client, player);
                            swapped = true;
                        }
                    }
                }
            } while (swapped);

            IronChestsTweaksClient.LOGGER.info("Sort complete!");

        } catch (Exception e) {
            IronChestsTweaksClient.LOGGER.error("Sort failed", e);
        }
    }

    private static void swapSlots(ScreenHandler handler, Slot slot1, Slot slot2, MinecraftClient client, ClientPlayerEntity player) {
        client.interactionManager.clickSlot(handler.syncId, slot1.id, 0, SlotActionType.PICKUP, player);
        client.interactionManager.clickSlot(handler.syncId, slot2.id, 0, SlotActionType.PICKUP, player);
        client.interactionManager.clickSlot(handler.syncId, slot1.id, 0, SlotActionType.PICKUP, player);
    }
}