package com.ordistudios.osapi.particle.option;

import com.ordistudios.osapi.particle.ParticleOption;
import com.ordistudios.osapi.utils.Vector3f;

public record TrailParticleOption(double x, double y, double z, Vector3f color, int duration) implements ParticleOption {
}
