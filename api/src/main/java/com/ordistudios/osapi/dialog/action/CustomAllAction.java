package com.ordistudios.osapi.dialog.action;

import com.ordistudios.osapi.items.nbt.CompoundTag;
import net.kyori.adventure.key.Key;

public record CustomAllAction(Key key, CompoundTag tag) implements Action {
}
