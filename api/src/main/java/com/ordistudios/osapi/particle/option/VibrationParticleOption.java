package com.ordistudios.osapi.particle.option;

import com.ordistudios.osapi.particle.ParticleOption;
import com.ordistudios.osapi.utils.position.BlockPosition;

public record VibrationParticleOption(int source, BlockPosition position, int entityId, float eyeHeight,
                                      int ticks) implements ParticleOption {
}
