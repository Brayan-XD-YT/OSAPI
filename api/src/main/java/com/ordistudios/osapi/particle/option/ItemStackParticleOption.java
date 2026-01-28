package com.ordistudios.osapi.particle.option;

import com.ordistudios.osapi.items.WrappedItemStack;
import com.ordistudios.osapi.particle.ParticleOption;

public record ItemStackParticleOption(WrappedItemStack stack) implements ParticleOption {
}
