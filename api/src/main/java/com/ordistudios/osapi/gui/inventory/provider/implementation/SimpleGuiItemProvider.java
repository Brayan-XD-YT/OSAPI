package com.ordistudios.osapi.gui.inventory.provider.implementation;

import com.ordistudios.axapi.context.HashMapContext;
import com.ordistudios.axapi.gui.inventory.BakedGuiItem;
import com.ordistudios.axapi.gui.inventory.GuiItem;
import com.ordistudios.axapi.gui.inventory.modifier.WrappedItemStackModifier;
import com.ordistudios.axapi.gui.inventory.provider.GuiItemProvider;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SimpleGuiItemProvider implements GuiItemProvider {
    private final GuiItem item;

    public SimpleGuiItemProvider(GuiItem item) {
        this.item = item;
    }

    @Override
    public CompletableFuture<BakedGuiItem> provide(HashMapContext context, List<WrappedItemStackModifier> modifiers) {
        return CompletableFuture.completedFuture(new BakedGuiItem(this.handleModifiers(this.item.stack().apply(context), modifiers).toBukkit(), event -> this.item.eventConsumer().accept(context, event)));
    }
}
