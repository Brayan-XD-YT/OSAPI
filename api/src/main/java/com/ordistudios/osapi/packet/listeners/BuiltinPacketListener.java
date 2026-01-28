package com.ordistudios.osapi.packet.listeners;

import com.ordistudios.osapi.events.PacketEntityInteractEvent;
import com.ordistudios.osapi.gui.SignInput;
import com.ordistudios.osapi.nms.wrapper.ServerPlayerWrapper;
import com.ordistudios.osapi.packet.ClientboundPacketTypes;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketListener;
import com.ordistudios.osapi.packet.ServerboundPacketTypes;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundAddEntityWrapper;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundBlockUpdateWrapper;
import com.ordistudios.osapi.packet.wrapper.clientbound.ClientboundSetPassengersWrapper;
import com.ordistudios.osapi.packet.wrapper.serverbound.ServerboundInteractWrapper;
import com.ordistudios.osapi.packet.wrapper.serverbound.ServerboundSignUpdateWrapper;
import com.ordistudios.osapi.packetentity.PacketEntity;
import com.ordistudios.osapi.packetentity.tracker.EntityTracker;
import com.ordistudios.osapi.utils.featureflags.FeatureFlags;
import org.bukkit.Bukkit;

public final class BuiltinPacketListener extends PacketListener {
    private final EntityTracker tracker;

    public BuiltinPacketListener(EntityTracker tracker) {
        this.tracker = tracker;
    }

    @Override
    public void onPacketSending(PacketEvent event) {
        if (event.type() == ClientboundPacketTypes.ADD_ENTITY && FeatureFlags.LISTEN_TO_RIDE_PACKET.get()) {
            if (this.tracker == null) {
                return;
            }

            ClientboundAddEntityWrapper wrapper = new ClientboundAddEntityWrapper(event);
            int entityId = wrapper.getEntityId();

            PacketEntity rider = this.tracker.findRider(entityId);
            if (rider == null) {
                return;
            }

            ClientboundSetPassengersWrapper passengersWrapper = new ClientboundSetPassengersWrapper(entityId, new int[]{rider.id()});
            ServerPlayerWrapper serverPlayerWrapper = ServerPlayerWrapper.wrap(event.player());
            serverPlayerWrapper.sendPacket(passengersWrapper);
        }
    }

    @Override
    public void onPacketReceive(PacketEvent event) {
        if (event.type() == ServerboundPacketTypes.INTERACT) {
            if (this.tracker == null) {
                return;
            }

            ServerboundInteractWrapper wrapper = new ServerboundInteractWrapper(event);
            PacketEntity entity = this.tracker.getById(wrapper.entityId());
            if (entity != null) {
                PacketEntityInteractEvent interactEvent = new PacketEntityInteractEvent(event.player(), entity, wrapper.type() == ServerboundInteractWrapper.ActionType.ATTACK, wrapper.action() instanceof ServerboundInteractWrapper.InteractionAtLocationAction action ? action.location() : null, wrapper.action() instanceof ServerboundInteractWrapper.InteractionAction action ? action.hand() : wrapper.action() instanceof ServerboundInteractWrapper.InteractionAtLocationAction interaction ? interaction.hand() : null);
                Bukkit.getPluginManager().callEvent(interactEvent);
            }
        } else if (event.type() == ServerboundPacketTypes.SIGN_UPDATE) {
            ServerboundSignUpdateWrapper wrapper = new ServerboundSignUpdateWrapper(event);
            SignInput signInput = SignInput.remove(event.player());

            if (signInput == null) {
                return;
            }

            signInput.getListener().accept(event.player(), wrapper.lines());
            com.ordistudios.osapi.scheduler.Scheduler.get().runAt(signInput.getLocation(), task -> {
                ServerPlayerWrapper playerWrapper = ServerPlayerWrapper.wrap(event.player());
                playerWrapper.sendPacket(new ClientboundBlockUpdateWrapper(signInput.getLocation(), signInput.getLocation().getBlock().getType()));
            });
        }
    }
}
