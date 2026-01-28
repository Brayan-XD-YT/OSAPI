package com.ordistudios.osapi.nms.v1_21_R7_paper.items.datacomponents.impl;

import com.ordistudios.osapi.items.nbt.CompoundTag;
import net.minecraft.world.item.component.CustomData;

public final class CustomDataDataComponent implements DataComponentHandler<CompoundTag, CustomData> {

    @Override
    public CustomData toNMS(CompoundTag from) {
        return CustomData.of(((com.ordistudios.osapi.nms.v1_21_R7_paper.items.nbt.CompoundTag) from).getParent());
    }

    @Override
    public CompoundTag fromNMS(CustomData data) {
        return new com.ordistudios.osapi.nms.v1_21_R7_paper.items.nbt.CompoundTag(data.getUnsafe());
    }
}
