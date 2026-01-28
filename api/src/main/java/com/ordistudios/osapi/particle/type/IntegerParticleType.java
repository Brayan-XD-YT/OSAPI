package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.IntegerParticleOption;

public final class IntegerParticleType implements ParticleType<IntegerParticleOption> {

    @Override
    public void write(IntegerParticleOption data, FriendlyByteBuf buf) {
        buf.writeInt(data.value());
    }

    @Override
    public IntegerParticleOption read(FriendlyByteBuf buf) {
        return new IntegerParticleOption(buf.readInt());
    }
}
