package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleOption;
import com.ordistudios.osapi.particle.ParticleType;

public final class SimpleParticleType implements ParticleType<ParticleOption> {

    @Override
    public void write(ParticleOption data, FriendlyByteBuf buf) {

    }

    @Override
    public ParticleOption read(FriendlyByteBuf buf) {
        return null;
    }
}
