package com.ordistudios.osapi.particle.option;

import com.ordistudios.osapi.particle.ParticleOption;
import com.ordistudios.osapi.utils.Vector3f;

public record DustParticleOption(Vector3f color, float scale) implements ParticleOption {
}
