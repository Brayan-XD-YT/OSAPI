package com.ordistudios.osapi.gui.inventory.modifier;

import com.ordistudios.osapi.items.WrappedItemStack;
import com.ordistudios.osapi.items.component.DataComponents;
import com.ordistudios.osapi.items.nbt.CompoundTag;

public enum DefaultWrappedItemStackModifier implements WrappedItemStackModifier {
    INSTANCE;

    @Override
    public WrappedItemStack modify(WrappedItemStack stack) {
        CompoundTag tag = stack.get(DataComponents.customData());
        tag.putBoolean("axapi-gui", true);
        stack.set(DataComponents.customData(), tag);
        return stack;
    }
}
