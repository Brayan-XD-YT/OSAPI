package com.ordistudios.osapi.utils.functions;

@FunctionalInterface
public interface ThrowingSupplier<T> {

    T get() throws Exception;
}
