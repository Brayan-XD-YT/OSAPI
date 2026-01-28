package com.ordistudios.osapi.packet.wrapper.clientbound;

import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.wrapper.PacketWrapper;

public final class ClientboundClearTitlesWrapper extends PacketWrapper {
    private boolean reset;

    public ClientboundClearTitlesWrapper(boolean reset) {
        this.reset = reset;
    }

    public ClientboundClearTitlesWrapper(PacketEvent event) {
        super(event);
    }

    @Override
    public void write(FriendlyByteBuf out) {
        out.writeBoolean(this.reset);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        this.reset = buf.readBoolean();
    }

    @Override
    public PacketType packetType() {
        return ClientboundPacketTypes.CLEAR_TITLES;
    }
}
