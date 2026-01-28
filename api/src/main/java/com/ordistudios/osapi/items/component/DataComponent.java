package com.ordistudios.osapi.items.component;

public interface DataComponent<T> {

    void apply(Object item, T t);

    T get(Object item);
}
