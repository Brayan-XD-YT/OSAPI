package com.ordistudios.osapi.items;

public interface HashedStack {

    boolean matches(WrappedItemStack stack, HashGenerator generator);
}
