package com.ordistudios.osapi.packet;

import com.ordistudios.osapi.utils.Version;

public record PacketType(String name, Version from, Version to) {
}
