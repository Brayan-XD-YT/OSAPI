package com.ordistudios.osapi.placeholders;

import com.ordistudios.osapi.reflection.ClassUtils;

public class PlaceholderArgument<T> {
    private final String name;
    private final PlaceholderArgumentResolver<T> resolver;

    public PlaceholderArgument(String name, Class<? extends PlaceholderArgumentResolver<T>> resolver) {
        this.name = name;
        this.resolver = ClassUtils.INSTANCE.create(resolver);
    }

    public PlaceholderArgumentResolver<T> resolver() {
        return this.resolver;
    }

    public String name() {
        return this.name;
    }
}
