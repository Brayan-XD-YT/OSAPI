package com.ordistudios.osapi.dialog.action;

import net.kyori.adventure.text.event.ClickEvent;

public record StaticAction(ClickEvent clickEvent) implements Action {
}
