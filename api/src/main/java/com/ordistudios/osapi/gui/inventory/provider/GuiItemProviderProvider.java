package com.ordistudios.osapi.gui.inventory.provider;

public interface GuiItemProviderProvider<T> {

    GuiItemProvider provide(T data);
}
