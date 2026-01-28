package com.ordistudios.osapi.nms.wrapper;

import com.ordistudios.osapi.selection.BlockSetter;
import com.ordistudios.osapi.selection.ParallelBlockSetter;
import org.bukkit.World;

import java.util.List;

public interface WorldWrapper extends Wrapper<World> {

    static WorldWrapper wrap(Object world) {
        return WrapperRegistry.WORLD.map(world);
    }

    BlockSetter setter();

    ParallelBlockSetter parallelSetter();

    List<ServerPlayerWrapper> players();
}
