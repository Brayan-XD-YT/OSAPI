package com.ordistudios.osapi.packetentity.meta.entity;

import com.ordistudios.osapi.items.WrappedItemStack;
import com.ordistudios.osapi.packetentity.meta.EntityMeta;
import com.ordistudios.osapi.packetentity.meta.Metadata;
import com.ordistudios.osapi.packetentity.meta.serializer.Accessors;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class ItemEntityMeta extends EntityMeta {

    public ItemEntityMeta(Metadata metadata) {
        super(metadata);
    }

    public void itemStack(WrappedItemStack itemStack) {
        this.metadata.set(Accessors.ITEM_SLOT, itemStack);
    }

    public WrappedItemStack itemStack() {
        return this.metadata.get(Accessors.ITEM_SLOT);
    }

    @Override
    protected void defineDefaults() {
        this.metadata.define(Accessors.ITEM_SLOT, WrappedItemStack.wrap(new ItemStack(Material.AIR)));
    }
}
