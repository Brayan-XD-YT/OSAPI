package com.ordistudios.osapi.packet.wrapper.clientbound;

import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.wrapper.PacketWrapper;

public final class ClientboundSetPassengersWrapper extends PacketWrapper {
    private int vehicleId;
    private int[] passengers;

    public ClientboundSetPassengersWrapper(PacketEvent event) {
        super(event);
    }

    public ClientboundSetPassengersWrapper(int vehicleId, int[] passengers) {
        this.vehicleId = vehicleId;
        this.passengers = passengers;
    }

    public int[] passengers() {
        return this.passengers;
    }

    public void passengers(int[] passengers) {
        this.passengers = passengers;
        this.markDirty();
    }

    public int vehicleId() {
        return this.vehicleId;
    }

    public void vehicleId(int vehicleId) {
        this.vehicleId = vehicleId;
        this.markDirty();
    }

    @Override
    public void write(FriendlyByteBuf out) {
        out.writeVarInt(this.vehicleId);
        out.writeVarIntArray(this.passengers);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        this.vehicleId = buf.readVarInt();
        this.passengers = buf.readVarIntArray();
    }

    @Override
    public PacketType packetType() {
        return ClientboundPacketTypes.SET_PASSENGERS;
    }
}
