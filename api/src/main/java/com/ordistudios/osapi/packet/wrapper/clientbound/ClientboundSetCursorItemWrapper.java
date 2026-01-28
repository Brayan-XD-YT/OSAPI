package com.ordistudios.osapi.packet.wrapper.clientbound;

import com.ordistudios.osapi.items.WrappedItemStack;
import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.wrapper.PacketWrapper;

public final class ClientboundSetCursorItemWrapper extends PacketWrapper {
    private WrappedItemStack itemStack;

    public ClientboundSetCursorItemWrapper(WrappedItemStack itemStack) {
        this.itemStack = itemStack;
    }

    public ClientboundSetCursorItemWrapper(PacketEvent event) {
        super(event);
    }

    public WrappedItemStack getItemStack() {
        return this.itemStack;
    }

    public void setItemStack(WrappedItemStack itemStack) {
        this.itemStack = itemStack;
    }

    @Override
    public void write(FriendlyByteBuf out) {
        out.writeItemStack(this.itemStack);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        this.itemStack = buf.readItemStack();
    }

    @Override
    public PacketType packetType() {
        return ClientboundPacketTypes.SET_CURSOR_ITEM;
    }
}
