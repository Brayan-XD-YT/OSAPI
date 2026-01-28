package com.ordistudios.osapi.gui.configuration.actions.implementation;

import com.ordistudios.osapi.context.HashMapContext;
import com.ordistudios.osapi.gui.configuration.actions.Action;
import com.ordistudios.osapi.gui.inventory.Gui;
import com.ordistudios.osapi.gui.inventory.GuiKeys;
import com.ordistudios.osapi.placeholders.PlaceholderHandler;
import com.ordistudios.osapi.placeholders.PlaceholderParameters;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public final class ConsoleCommandAction extends Action<String> {

    public ConsoleCommandAction(String data) {
        super(data);
    }

    @Override
    public String transform(String data) {
        return data;
    }

    @Override
    public void run(Player player, HashMapContext context) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), PlaceholderHandler.parseWithPlaceholderAPI(this.value(), new PlaceholderParameters()
                .withParameters(Player.class, player)
                .withParameters(Gui.class, context.get(GuiKeys.GUI))
        ));
    }
}
