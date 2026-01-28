package com.ordistudios.osapi.particle;

import com.ordistudios.osapi.packet.FriendlyByteBuf;

public interface ParticleType<T extends ParticleOption> {

    void write(T data, FriendlyByteBuf buf);

    T read(FriendlyByteBuf buf);
}
