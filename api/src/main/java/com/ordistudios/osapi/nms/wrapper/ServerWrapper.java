package com.ordistudios.osapi.nms.wrapper;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import org.bukkit.OfflinePlayer;
import org.bukkit.Server;

public interface ServerWrapper extends Wrapper<Server> {
    ServerWrapper INSTANCE = WrapperRegistry.SERVER.map(null);

    int nextEntityId();

    OfflinePlayer getCachedOfflinePlayer(String name);

    Object transformPacket(FriendlyByteBuf buf);
}
