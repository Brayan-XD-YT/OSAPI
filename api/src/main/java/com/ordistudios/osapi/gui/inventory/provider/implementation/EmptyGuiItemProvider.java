package com.ordistudios.osapi.gui.inventory.provider.implementation;

import com.ordistudios.osapi.context.HashMapContext;
import com.ordistudios.osapi.gui.inventory.BakedGuiItem;
import com.ordistudios.osapi.gui.inventory.modifier.WrappedItemStackModifier;
import com.ordistudios.axapi.gui.inventory.provider.GuiItemProvider;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class EmptyGuiItemProvider implements GuiItemProvider {
    public static final EmptyGuiItemProvider INSTANCE = new EmptyGuiItemProvider();
    private static final BakedGuiItem EMPTY_ITEM = new BakedGuiItem(new ItemStack(Material.AIR), event -> {});
    private static final CompletableFuture<BakedGuiItem> FUTURE = CompletableFuture.completedFuture(EMPTY_ITEM);

    @Override
    public CompletableFuture<BakedGuiItem> provide(HashMapContext context, List<WrappedItemStackModifier> modifiers) {
        return FUTURE;
    }
}
