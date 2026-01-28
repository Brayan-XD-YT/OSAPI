package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.FloatParticleOption;

public final class FloatParticleType implements ParticleType<FloatParticleOption> {

    @Override
    public void write(FloatParticleOption data, FriendlyByteBuf buf) {
        buf.writeFloat(data.value());
    }

    @Override
    public FloatParticleOption read(FriendlyByteBuf buf) {
        return new FloatParticleOption(buf.readFloat());
    }
}
