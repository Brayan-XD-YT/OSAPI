package com.ordistudios.osapi.gui.configuration.actions.implementation;

import com.ordistudios.osapi.context.HashMapContext;
import com.ordistudios.osapi.gui.configuration.actions.Action;
import com.ordistudios.osapi.gui.inventory.Gui;
import com.ordistudios.osapi.gui.inventory.GuiKeys;
import com.ordistudios.osapi.nms.wrapper.ServerPlayerWrapper;
import com.ordistudios.osapi.placeholders.PlaceholderHandler;
import com.ordistudios.osapi.placeholders.PlaceholderParameters;
import com.ordistudios.osapi.utils.StringUtils;
import org.bukkit.entity.Player;

public final class MessageAction extends Action<String> {

    public MessageAction(String data) {
        super(data);
    }

    @Override
    public String transform(String data) {
        return data;
    }

    @Override
    public void run(Player player, HashMapContext context) {
        ServerPlayerWrapper wrapper = ServerPlayerWrapper.wrap(player);
        wrapper.message(StringUtils.format(PlaceholderHandler.parseWithPlaceholderAPI(this.value(), new PlaceholderParameters()
                .withParameters(Player.class, player)
                .withParameters(Gui.class, context.get(GuiKeys.GUI))
        )));
    }
}
