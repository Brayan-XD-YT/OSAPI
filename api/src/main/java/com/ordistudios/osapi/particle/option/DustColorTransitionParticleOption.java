package com.ordistudios.osapi.particle.option;

import com.ordistudios.osapi.particle.ParticleOption;
import com.ordistudios.osapi.utils.Vector3f;

public record DustColorTransitionParticleOption(Vector3f color1, Vector3f color2, float scale) implements ParticleOption {
}
