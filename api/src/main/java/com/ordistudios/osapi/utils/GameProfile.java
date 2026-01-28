package com.ordistudios.osapi.utils;

import com.ordistudios.osapi.items.component.type.ProfileProperties;

import java.util.UUID;

public record GameProfile(String name, UUID uuid, ProfileProperties properties) {
}
