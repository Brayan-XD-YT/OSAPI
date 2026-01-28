package com.ordistudios.osapi.nms.v1_21_R7_paper.items.datacomponents.impl;

import com.ordistudios.osapi.items.components.data.CustomModelData;

public final class CustomModelDataDataComponent implements DataComponentHandler<CustomModelData, net.minecraft.world.item.component.CustomModelData> {

    @Override
    public net.minecraft.world.item.component.CustomModelData toNMS(CustomModelData from) {
        return new net.minecraft.world.item.component.CustomModelData(from.floats(), from.flags(), from.strings(), from.colors());
    }

    @Override
    public CustomModelData fromNMS(net.minecraft.world.item.component.CustomModelData data) {
        return new CustomModelData(data.floats(), data.flags(), data.strings(), data.colors());
    }
}
