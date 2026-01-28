package com.ordistudios.osapi.packet.wrapper.clientbound;

import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.wrapper.PacketWrapper;
import net.kyori.adventure.text.Component;

public final class ClientboundSetActionBarTextWrapper extends PacketWrapper {
    private Component text;

    public ClientboundSetActionBarTextWrapper(Component text) {
        this.text = text;
    }

    public ClientboundSetActionBarTextWrapper(PacketEvent event) {
        super(event);
    }

    @Override
    public void write(FriendlyByteBuf out) {
        out.writeComponent(this.text);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        this.text = buf.readComponent();
    }

    @Override
    public PacketType packetType() {
        return ClientboundPacketTypes.ACTION_BAR;
    }
}
