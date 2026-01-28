package com.ordistudios.osapi.serializers.impl;

import com.ordistudios.osapi.items.WrappedItemStack;
import com.ordistudios.osapi.serializers.Serializer;
import org.bukkit.inventory.ItemStack;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

public class ItemStackSerializer implements Serializer<ItemStack, String> {

    @Override
    public String serialize(ItemStack object) {
        return Base64Coder.encodeLines(WrappedItemStack.wrap(object).serialize());
    }

    @Override
    public ItemStack deserialize(String value) {
        return WrappedItemStack.wrap(Base64Coder.decodeLines(value)).toBukkit();
    }
}
