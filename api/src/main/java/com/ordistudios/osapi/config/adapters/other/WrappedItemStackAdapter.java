package com.ordistudios.osapi.config.adapters.other;

import com.ordistudios.osapi.config.adapters.TypeAdapter;
import com.ordistudios.osapi.config.adapters.TypeAdapterHolder;
import com.ordistudios.osapi.items.WrappedItemStack;
import com.ordistudios.osapi.utils.ItemBuilder;
import com.ordistudios.osapi.utils.UncheckedUtils;

import java.lang.reflect.Type;
import java.util.Map;

public final class WrappedItemStackAdapter implements TypeAdapter<WrappedItemStack, Map<String, Object>> {

    @Override
    public WrappedItemStack deserialize(TypeAdapterHolder holder, Object input, Type type) {
        if (input instanceof Map<?, ?> map) {
            Map<Object, Object> castedMap = UncheckedUtils.unsafeCast(map);
            return ItemBuilder.create(castedMap).wrapped();
        }

        throw new IllegalArgumentException();
    }

    @Override
    public Map<String, Object> serialize(TypeAdapterHolder holder, WrappedItemStack value, Type type) {
        return UncheckedUtils.unsafeCast(ItemBuilder.create(value).serialize(true));
    }
}
