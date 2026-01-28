package com.ordistudios.osapi.packet.wrapper.clientbound;

import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.wrapper.PacketWrapper;

public final class ClientboundSetTitlesAnimationWrapper extends PacketWrapper {
    private int fadeIn;
    private int stay;
    private int fadeOut;

    public ClientboundSetTitlesAnimationWrapper(int fadeIn, int stay, int fadeOut) {
        this.fadeIn = fadeIn;
        this.stay = stay;
        this.fadeOut = fadeOut;
    }

    public ClientboundSetTitlesAnimationWrapper(PacketEvent event) {
        super(event);
    }

    @Override
    public void write(FriendlyByteBuf out) {
        out.writeInt(this.fadeIn);
        out.writeInt(this.stay);
        out.writeInt(this.fadeOut);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        this.fadeIn = buf.readInt();
        this.stay = buf.readInt();
        this.fadeOut = buf.readInt();
    }

    @Override
    public PacketType packetType() {
        return ClientboundPacketTypes.SET_TITLE_ANIMATION;
    }
}
