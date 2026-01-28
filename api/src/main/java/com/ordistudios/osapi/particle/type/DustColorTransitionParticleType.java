package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.DustColorTransitionParticleOption;
import com.ordistudios.osapi.utils.Colors;

public final class DustColorTransitionParticleType implements ParticleType<DustColorTransitionParticleOption> {

    @Override
    public void write(DustColorTransitionParticleOption data, FriendlyByteBuf buf) {
        buf.writeInt(Colors.fromVector(data.color1()));
        buf.writeInt(Colors.fromVector(data.color2()));
        buf.writeFloat(data.scale());
    }

    @Override
    public DustColorTransitionParticleOption read(FriendlyByteBuf buf) {
        return new DustColorTransitionParticleOption(Colors.toVector(buf.readInt()), Colors.toVector(buf.readInt()), buf.readFloat());
    }
}
