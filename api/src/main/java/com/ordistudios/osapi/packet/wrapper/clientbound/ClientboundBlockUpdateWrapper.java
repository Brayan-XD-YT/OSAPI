package com.ordistudios.osapi.packet.wrapper.clientbound;

import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.wrapper.PacketWrapper;
import com.ordistudios.osapi.utils.position.BlockPosition;
import com.ordistudios.osapi.utils.position.ImmutableBlockPosition;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;

public final class ClientboundBlockUpdateWrapper extends PacketWrapper {
    private BlockPosition position;
    private BlockData blockData;

    public ClientboundBlockUpdateWrapper(Location position, Material material) {
        this.position = new ImmutableBlockPosition(position.getBlockX(), position.getBlockY(), position.getBlockZ());
        this.blockData = material.createBlockData();
    }

    public ClientboundBlockUpdateWrapper(BlockPosition position, Material material) {
        this.position = position.immutable();
        this.blockData = material.createBlockData();
    }

    public ClientboundBlockUpdateWrapper(PacketEvent event) {
        super(event);
    }

    @Override
    public void write(FriendlyByteBuf out) {
        out.writeBlockPos(this.position);
        out.writeBlockData(this.blockData);
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        this.position = buf.readBlockPosition();
        this.blockData = buf.readBlockData();
    }

    @Override
    public PacketType packetType() {
        return ClientboundPacketTypes.BLOCK_UPDATE;
    }
}
