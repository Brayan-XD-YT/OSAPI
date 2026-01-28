package com.ordistudios.osapi.config.adapters.other;

import com.ordistudios.osapi.config.adapters.TypeAdapter;
import com.ordistudios.osapi.config.adapters.TypeAdapterHolder;

import java.lang.reflect.Type;
import java.math.BigInteger;

public final class BigIntegerAdapter implements TypeAdapter<BigInteger, String> {

    @Override
    public BigInteger deserialize(TypeAdapterHolder holder, Object input, Type type) {
        if (input instanceof String str) {
            return new BigInteger(str);
        } else if (input instanceof Number number) {
            return BigInteger.valueOf(number.longValue());
        }

        throw new IllegalArgumentException("Can't convert %s into a BigInteger!".formatted(input.getClass()));
    }

    @Override
    public String serialize(TypeAdapterHolder holder, BigInteger value, Type type) {
        return value.toString();
    }
}
