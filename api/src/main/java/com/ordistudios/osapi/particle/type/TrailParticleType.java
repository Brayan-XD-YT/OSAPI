package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.TrailParticleOption;
import com.ordistudios.osapi.utils.Colors;

public final class TrailParticleType implements ParticleType<TrailParticleOption> {

    @Override
    public void write(TrailParticleOption data, FriendlyByteBuf buf) {
        buf.writeDouble(data.x());
        buf.writeDouble(data.y());
        buf.writeDouble(data.z());
        buf.writeInt(Colors.fromVector(data.color()));
        buf.writeVarInt(data.duration());
    }

    @Override
    public TrailParticleOption read(FriendlyByteBuf buf) {
        return new TrailParticleOption(buf.readDouble(), buf.readDouble(), buf.readDouble(), Colors.toVector(buf.readInt()), buf.readVarInt());
    }
}
