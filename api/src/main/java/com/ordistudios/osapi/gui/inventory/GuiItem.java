package com.ordistudios.osapi.gui.inventory;

import com.ordistudios.osapi.context.HashMapContext;
import com.ordistudios.osapi.items.WrappedItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.util.function.BiConsumer;
import java.util.function.Function;

public record GuiItem(Function<HashMapContext, WrappedItemStack> stack,
                      BiConsumer<HashMapContext, InventoryClickEvent> eventConsumer) {

    public GuiItem(Function<HashMapContext, WrappedItemStack> stack) {
        this(stack, (ctx, event) -> {});
    }
}
