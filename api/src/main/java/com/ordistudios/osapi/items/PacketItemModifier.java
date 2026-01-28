package com.ordistudios.osapi.items;

import com.ordistudios.osapi.nms.wrapper.ServerPlayerWrapper;
import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketEvents;
import com.ordistudios.osapi.packet.PacketListener;
import com.ordistudios.osapi.packet.ServerboundPacketTypes;
import com.ordistudios.osapi.packet.data.MerchantOffer;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundContainerSetContentWrapper;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundContainerSetSlotWrapper;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundEntityMetadataWrapper;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundMerchantOffersWrapper;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundSetCursorItemWrapper;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundSetEquipmentWrapper;
import com.ordistudios.osapi.packet.wrapper.serverbound.ServerboundContainerClickWrapper;
import com.ordistudios.osapi.packet.wrapper.serverbound.ServerboundSetCreativeModeSlotWrapper;
import com.ordistudios.osapi.packetentity.meta.Metadata;
import com.ordistudios.osapi.utils.EquipmentSlot;
import com.ordistudios.osapi.utils.Pair;
import com.ordistudios.osapi.utils.Version;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PacketItemModifier {
    private static boolean listening = false;
    private static final ObjectArrayList<PacketItemModifierListener> listeners = new ObjectArrayList<>();
    // If we have two items with the same hash, we can't just remove, as a different item might need the same stack
    private static final Map<Player, HashedStack> stacks = new ConcurrentHashMap<>();

    public static void registerModifierListener(PacketItemModifierListener listener) {
        if (!listening) {
            registerListener();
        }

        if (!listeners.contains(listener)) {
            listeners.add(listener);
            listening = true;
        }
    }

    private static void registerListener() {
        PacketEvents.INSTANCE.addListener(new PacketListener() {
            @Override
            public void onPacketSending(PacketEvent event) {
                if (!PacketItemModifier.isListening()) {
                    return;
                }

                if (event.type() == ClientboundPacketTypes.CONTAINER_SET_SLOT) {
                    ClientboundContainerSetSlotWrapper wrapper = new ClientboundContainerSetSlotWrapper(event);
                    PacketItemModifier.callModify(wrapper.stack(), event.player(), Context.SET_SLOT);
                    wrapper.markDirty();
                } else if (event.type() == ClientboundPacketTypes.CONTAINER_CONTENT) {
                    ClientboundContainerSetContentWrapper wrapper = new ClientboundContainerSetContentWrapper(event);
                    for (WrappedItemStack item : wrapper.items()) {
                        PacketItemModifier.callModify(item, event.player(), Context.SET_CONTENTS);
                    }

                    PacketItemModifier.callModify(wrapper.carriedItem(), event.player(), Context.SET_CONTENTS);
                    wrapper.markDirty();
                } else if (event.type() == ClientboundPacketTypes.SET_CURSOR_ITEM) {
                    ClientboundSetCursorItemWrapper wrapper = new ClientboundSetCursorItemWrapper(event);
                    ServerPlayerWrapper serverPlayer = ServerPlayerWrapper.wrap(event.player());
                    if (Version.getServerVersion().isNewerThanOrEqualTo(Version.v1_21_4)) {
                        WrappedItemStack copy = wrapper.getItemStack().copy();
                        HashedStack hashedStack = copy.toHashedStack(serverPlayer.hashGenerator());
                        PacketItemModifier.callModify(wrapper.getItemStack(), event.player(), Context.SET_CURSOR);
                        if (!copy.equals(wrapper.getItemStack())) {
                            stacks.put(event.player(), hashedStack);
                        }
                    } else {
                        PacketItemModifier.callModify(wrapper.getItemStack(), event.player(), Context.SET_CURSOR);
                    }

                    wrapper.markDirty();
                } else if (event.type() == ClientboundPacketTypes.SET_EQUIPMENT) {
                    ClientboundSetEquipmentWrapper wrapper = new ClientboundSetEquipmentWrapper(event);
                    for (Pair<EquipmentSlot, WrappedItemStack> item : wrapper.items()) {
                        PacketItemModifier.callModify(item.second(), event.player(), Context.EQUIPMENT);
                    }
                    wrapper.markDirty();
                } else if (event.type() == ClientboundPacketTypes.MERCHANT_OFFERS) {
                    ClientboundMerchantOffersWrapper wrapper = new ClientboundMerchantOffersWrapper(event);
                    for (MerchantOffer offer : wrapper.merchantOffers()) {
                        PacketItemModifier.callModify(offer.getItem1(), event.player(), Context.MERCHANT_OFFER);
                        offer.getItem2().ifPresent(cost -> {
                            PacketItemModifier.callModify(cost, event.player(), Context.MERCHANT_OFFER);

                        });
                        PacketItemModifier.callModify(offer.getOutput(), event.player(), Context.MERCHANT_OFFER);
                    }
                    wrapper.markDirty();
                } else if (event.type() == ClientboundPacketTypes.SET_ENTITY_DATA) {
                    ClientboundEntityMetadataWrapper wrapper = new ClientboundEntityMetadataWrapper(event);
                    for (Metadata.DataItem<?> item : wrapper.items()) {
                        if (item.getValue() instanceof WrappedItemStack stack) {
                            PacketItemModifier.callModify(stack, event.player(), Context.DROPPED_ITEM);
                        }
                    }
                    wrapper.markDirty();
                }
            }

            @Override
            public void onPacketReceive(PacketEvent event) {
                if (event.type() == ServerboundPacketTypes.SET_CREATIVE_MODE_SLOT) {
                    ServerboundSetCreativeModeSlotWrapper wrapper = new ServerboundSetCreativeModeSlotWrapper(event);
                    PacketItemModifier.restore(wrapper.stack());
                    wrapper.markDirty();
                } else if (event.type() == ServerboundPacketTypes.CONTAINER_CLICK && Version.getServerVersion().isNewerThanOrEqualTo(Version.v1_21_4)) {
                    ServerboundContainerClickWrapper wrapper = new ServerboundContainerClickWrapper(event);
                    HashedStack stack = stacks.remove(event.player());
                    if (stack != null) {
                        wrapper.setCarriedItem(stack);
                        wrapper.markDirty();
                    }
                }
            }
        });
    }

    public static void unregister(PacketItemModifierListener listener) {
        listeners.remove(listener);
        if (listeners.isEmpty()) {
            listening = false;
        }
    }

    public static boolean isListening() {
        return listening;
    }

    public static void callModify(WrappedItemStack itemStack, Player player, Context context) {
        for (PacketItemModifierListener listener : listeners) {
            listener.modifyItemStack(player, itemStack, context);
        }
    }

    public static void restore(WrappedItemStack itemStack) {
        for (PacketItemModifierListener listener : listeners) {
            listener.restore(itemStack);
        }
    }

    public enum Context {
        SET_SLOT,
        SET_CURSOR,
        SET_CONTENTS,
        EQUIPMENT,
        DROPPED_ITEM,
        MERCHANT_OFFER
    }
}
