package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.DustParticleOption;
import com.ordistudios.osapi.utils.Colors;

public final class DustParticleType implements ParticleType<DustParticleOption> {

    @Override
    public void write(DustParticleOption data, FriendlyByteBuf buf) {
        buf.writeInt(Colors.fromVector(data.color()));
        buf.writeFloat(data.scale());
    }

    @Override
    public DustParticleOption read(FriendlyByteBuf buf) {
        return new DustParticleOption(Colors.toVector(buf.readInt()), buf.readFloat());
    }
}
