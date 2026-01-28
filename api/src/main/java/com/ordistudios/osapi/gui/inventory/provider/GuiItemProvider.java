package com.ordistudios.osapi.gui.inventory.provider;

import com.ordistudios.osapi.context.HashMapContext;
import com.ordistudios.osapi.gui.inventory.BakedGuiItem;
import com.ordistudios.osapi.gui.inventory.GuiItem;
import com.ordistudios.osapi.gui.inventory.modifier.WrappedItemStackModifier;
import com.ordistudios.axapi.gui.inventory.provider.implementation.AsyncGuiItemProvider;
import com.ordistudios.axapi.gui.inventory.provider.implementation.CachingGuiItemProvider;
import com.ordistudios.axapi.items.WrappedItemStack;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface GuiItemProvider {

    static GuiItemProvider async(GuiItem item) {
        return new AsyncGuiItemProvider(item);
    }

    static GuiItemProvider caching(GuiItem item) {
        return new CachingGuiItemProvider(item);
    }

    CompletableFuture<BakedGuiItem> provide(HashMapContext context, List<WrappedItemStackModifier> modifiers);

    default WrappedItemStack handleModifiers(WrappedItemStack stack, List<WrappedItemStackModifier> modifiers) {
        for (WrappedItemStackModifier modifier : modifiers) {
            stack = modifier.modify(stack);
        }

        return stack;
    }
}
