package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.SpellParticleOption;

public final class SpellParticleType implements ParticleType<SpellParticleOption> {

    @Override
    public void write(SpellParticleOption data, FriendlyByteBuf buf) {
        buf.writeInt(data.color());
        buf.writeFloat(data.power());
    }

    @Override
    public SpellParticleOption read(FriendlyByteBuf buf) {
        return new SpellParticleOption(buf.readInt(), buf.readFloat());
    }
}
