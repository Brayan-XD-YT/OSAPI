package com.ordistudios.osapi.packetentity.meta.serializer;

public record EntityDataAccessor<T>(int id, EntityDataSerializer<T> serializers) {
}
