package com.ordistudios.axapi.gui.inventory.provider.implementation;

import com.ordistudios.axapi.context.HashMapContext;
import com.ordistudios.axapi.gui.inventory.BakedGuiItem;
import com.ordistudios.axapi.gui.inventory.GuiItem;
import com.ordistudios.axapi.gui.inventory.modifier.WrappedItemStackModifier;
import com.ordistudios.axapi.gui.inventory.provider.GuiItemProvider;
import com.ordistudios.axapi.items.WrappedItemStack;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class AsyncGuiItemProvider implements GuiItemProvider {
    private final GuiItem item;

    public AsyncGuiItemProvider(GuiItem item) {
        this.item = item;
    }

    @Override
    public CompletableFuture<BakedGuiItem> provide(HashMapContext context, List<WrappedItemStackModifier> modifiers) {
        return CompletableFuture.supplyAsync(() -> {
            WrappedItemStack wrappedItemStack = this.item.stack().apply(context);
            return new BakedGuiItem(this.handleModifiers(wrappedItemStack, modifiers).toBukkit(), event -> this.item.eventConsumer().accept(context, event));
        });
    }
}
