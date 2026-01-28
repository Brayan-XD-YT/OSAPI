package com.ordistudios.osapi.items.components;

import com.ordistudios.osapi.items.WrappedItemStack;

public interface DataComponent<T> {

    void apply(WrappedItemStack stack, T data);

    T getData(WrappedItemStack stack);
}
