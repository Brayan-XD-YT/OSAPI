package com.ordistudios.osapi.gui.inventory.builder;

import com.ordistudios.osapi.gui.inventory.GuiBuilder;
import com.ordistudios.osapi.gui.inventory.implementation.DynamicGui;
import org.bukkit.entity.Player;

public class DynamicGuiBuilder extends GuiBuilder<DynamicGui, DynamicGuiBuilder> {

    @Override
    public DynamicGui build(Player player) {
        return new DynamicGui(player, this.titleProvider, this.type, this.rows, this.context, this.modifiers);
    }
}
