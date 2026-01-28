package com.ordistudios.osapi.nms;

import com.ordistudios.osapi.gui.AnvilInput;
import com.ordistudios.osapi.gui.SignInput;
import com.ordistudios.osapi.items.component.DataComponentImpl;
import com.ordistudios.osapi.items.components.DataComponent;
import com.ordistudios.osapi.items.nbt.CompoundTag;
import com.ordistudios.osapi.loot.LootTable;
import com.ordistudios.osapi.nms.wrapper.ServerPlayerWrapper;
import com.ordistudios.osapi.nms.wrapper.WrapperMapper;
import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packetentity.PacketEntity;
import com.ordistudios.osapi.serializers.Serializer;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public interface NMSHandler {

    Serializer<Object, Component> componentSerializer();

    int getProtocolVersionId(Player player);

    PacketEntity createEntity(EntityType entityType, Location location);

    CompoundTag newTag();

    void openSignInput(SignInput signInput);

    void setTitle(Inventory inventory, Component title);

    DataComponentImpl dataComponents();

    ServerPlayerWrapper dummyPlayer();

    LootTable lootTable(Key key);

    void openAnvilInput(AnvilInput anvilInput);

    <T extends WrapperMapper<?>> T mapper(String id);

    FriendlyByteBuf newBuf();

    default <T extends DataComponent<?>> T getDataComponent(String id) {
        return null;
    }
}
