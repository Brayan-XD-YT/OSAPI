package com.ordistudios.osapi.gui.configuration.actions.implementation;

import com.ordistudios.osapi.context.HashMapContext;
import com.ordistudios.osapi.gui.configuration.actions.Action;
import com.ordistudios.osapi.gui.inventory.Gui;
import com.ordistudios.osapi.gui.inventory.GuiKeys;
import org.bukkit.entity.Player;

public final class RefreshAction extends Action<String> {

    public RefreshAction(String data) {
        super(data);
    }

    @Override
    public String transform(String data) {
        return "";
    }

    @Override
    public void run(Player player, HashMapContext context) {
        Gui gui = context.get(GuiKeys.GUI);
        gui.open();
    }
}
