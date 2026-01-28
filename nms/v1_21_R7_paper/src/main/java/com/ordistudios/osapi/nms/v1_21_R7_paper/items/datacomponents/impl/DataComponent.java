package com.ordistudios.osapi.nms.v1_21_R7_paper.items.datacomponents.impl;

import com.ordistudios.osapi.items.WrappedItemStack;
import net.minecraft.core.component.DataComponentType;
import org.jetbrains.annotations.NotNull;

public final class DataComponent {

    public static <T, Z> com.ordistudios.osapi.items.components.DataComponent<T> create(DataComponentType<@NotNull Z> type, DataComponentHandler<T, Z> handler) {
        return new com.ordistudios.osapi.items.components.DataComponent<T>() {

            @Override
            public void apply(WrappedItemStack stack, T data) {
                handler.apply(stack, type, data);
            }

            @Override
            public T getData(WrappedItemStack stack) {
                return handler.getData(stack, type);
            }
        };
    }
}
