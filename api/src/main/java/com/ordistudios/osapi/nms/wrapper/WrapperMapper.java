package com.ordistudios.osapi.nms.wrapper;

public interface WrapperMapper<T extends Wrapper<?>> {

    T map(Object object);
}
