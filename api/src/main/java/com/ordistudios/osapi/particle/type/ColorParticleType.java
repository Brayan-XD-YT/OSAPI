package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.ColorParticleOption;
import com.ordistudios.osapi.utils.Colors;

public final class ColorParticleType implements ParticleType<ColorParticleOption> {

    @Override
    public void write(ColorParticleOption data, FriendlyByteBuf buf) {
        buf.writeInt(Colors.fromVector(data.color()));
    }

    @Override
    public ColorParticleOption read(FriendlyByteBuf buf) {
        return new ColorParticleOption(Colors.toVector(buf.readInt()));
    }
}
