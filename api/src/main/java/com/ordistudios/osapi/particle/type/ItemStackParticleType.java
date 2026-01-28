package com.ordistudios.osapi.particle.type;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.particle.ParticleType;
import com.ordistudios.osapi.particle.option.ItemStackParticleOption;

public final class ItemStackParticleType implements ParticleType<ItemStackParticleOption> {

    @Override
    public void write(ItemStackParticleOption data, FriendlyByteBuf buf) {
        buf.writeItemStack(data.stack());
    }

    @Override
    public ItemStackParticleOption read(FriendlyByteBuf buf) {
        return new ItemStackParticleOption(buf.readItemStack());
    }
}
