package com.ordistudios.osapi.utils;

public class UncheckedUtils {

    public static <T> T unsafeCast(Object object) {
        return (T) object;
    }
}
