package com.ordistudios.osapi.packet.wrapper;

import com.ordistudios.osapi.nms.wrapper.ServerWrapper;
import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.exception.PacketReadingException;

public abstract class PacketWrapper {
    private Object cachedPacket;
    private boolean dirty;

    public PacketWrapper() {
        this(null);
    }

    public PacketWrapper(PacketEvent event) {
        if (event != null) {
            FriendlyByteBuf buf = event.in();
            if (buf == null) {
                throw PacketReadingException.INSTANCE;
            }

            event.setWrapper(this);
            this.read(buf);
        }
    }

    public abstract void write(FriendlyByteBuf out);

    public abstract void read(FriendlyByteBuf buf);

    public void markDirty() {
        this.dirty = true;
    }

    public Object cached() {
        if (this.cachedPacket == null || this.dirty) {
            FriendlyByteBuf buf = FriendlyByteBuf.alloc();
            buf.writeVarInt(ClientboundPacketTypes.forPacketType(this.packetType()));
            this.write(buf);
            this.cachedPacket = ServerWrapper.INSTANCE.transformPacket(buf);
            this.dirty = false;
        }

        return this.cachedPacket;
    }

    public abstract PacketType packetType();
}
