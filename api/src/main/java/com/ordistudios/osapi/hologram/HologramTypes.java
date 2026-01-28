package com.ordistudios.osapi.hologram;

import com.ordistudios.osapi.hologram.page.DroppedItemHologramPage;
import com.ordistudios.osapi.hologram.page.TextDisplayHologramPage;
import com.ordistudios.osapi.items.WrappedItemStack;

public final class HologramTypes {
    public static final HologramType<String> TEXT = new HologramType<>(TextDisplayHologramPage::new);
    public static final HologramType<WrappedItemStack> ITEM_STACK = new HologramType<>(DroppedItemHologramPage::new);
//    public static final HologramType<EntityType> ENTITY = new HologramType<>();
//    public static final HologramType<WrappedItemStack> HEAD = new HologramType<>();
}
