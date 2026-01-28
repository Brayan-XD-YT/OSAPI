package com.ordistudios.osapi.config.adapters.primitive;

import com.ordistudios.osapi.config.adapters.TypeAdapter;
import com.ordistudios.osapi.config.adapters.TypeAdapterHolder;

import java.lang.reflect.Type;
import java.math.BigInteger;

public final class LongAdapter implements TypeAdapter<Long, Long> {

    @Override
    public Long deserialize(TypeAdapterHolder registry, Object input, Type type) {
        if (input instanceof Number num) {
            return this.getValue(num);
        }

        if (input instanceof String str) {
            return this.getValue(Double.parseDouble(str));
        }

        throw new IllegalArgumentException("Can't make a long from a " + input.getClass());
    }

    private Long getValue(Number number) {
        return number instanceof BigInteger bigInteger ? bigInteger.longValueExact() : number.longValue();
    }

    @Override
    public Long serialize(TypeAdapterHolder registry, Long value, Type type) {
        return value;
    }
}
