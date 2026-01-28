package com.ordistudios.osapi.gui.inventory;

import com.ordistudios.osapi.gui.inventory.implementation.DynamicGui;
import com.ordistudios.osapi.gui.inventory.provider.implementation.AsyncGuiItemProvider;
import com.ordistudios.osapi.items.WrappedItemStack;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class GuiTest {

    public static void test() {
        DynamicGui gui = GuiBuilder.createDynamic()
                .title(ctx -> Component.text("oreo"))
                .rows(6)
                .build(null);

        gui.setItem(0, new AsyncGuiItemProvider(new GuiItem(ctx -> WrappedItemStack.wrap(new ItemStack(Material.STONE)), (ctx, event) -> {

        })));
    }
}
