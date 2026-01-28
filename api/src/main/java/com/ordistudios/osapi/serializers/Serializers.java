package com.ordistudios.osapi.serializers;

import com.ordistudios.osapi.serializers.impl.ItemArraySerializer;
import com.ordistudios.osapi.serializers.impl.ItemStackSerializer;
import com.ordistudios.osapi.serializers.impl.LocationSerializer;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

public class Serializers {
    public static final Serializer<Location, String> LOCATION = new LocationSerializer();

    public static final Serializer<ItemStack, String> ITEM_STACK = new ItemStackSerializer();

    public static final Serializer<ItemStack[], byte[]> ITEM_ARRAY = new ItemArraySerializer();
}
