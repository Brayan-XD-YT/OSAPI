package com.ordistudios.osapi.dialog;

import com.ordistudios.osapi.dialog.action.Action;
import net.kyori.adventure.text.Component;

import javax.annotation.Nullable;

public record ActionButton(Component label, @Nullable Component tooltip, int width, @Nullable Action action) {

}
