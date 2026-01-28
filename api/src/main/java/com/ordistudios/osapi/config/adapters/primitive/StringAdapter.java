package com.ordistudios.osapi.config.adapters.primitive;

import com.ordistudios.osapi.config.adapters.TypeAdapter;
import com.ordistudios.osapi.config.adapters.TypeAdapterHolder;

import java.lang.reflect.Type;

public final class StringAdapter implements TypeAdapter<String, String> {

    @Override
    public String deserialize(TypeAdapterHolder holder, Object input, Type type) {
        if (input instanceof String str) {
            return str;
        }

        return input.toString();
    }

    @Override
    public String serialize(TypeAdapterHolder holder, String value, Type type) {
        return value;
    }
}
