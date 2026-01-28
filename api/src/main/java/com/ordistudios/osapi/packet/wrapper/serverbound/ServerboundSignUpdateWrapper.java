package com.ordistudios.osapi.packet.wrapper.serverbound;

import com.ordistudios.osapi.packet.FriendlyByteBuf;
import com.ordistudios.osapi.packet.PacketEvent;
import com.ordistudios.osapi.packet.PacketType;
import com.ordistudios.osapi.packet.ServerboundPacketTypes;
import com.ordistudios.osapi.packet.wrapper.PacketWrapper;
import com.ordistudios.osapi.utils.Version;
import com.ordistudios.osapi.utils.featureflags.FeatureFlags;
import com.ordistudios.osapi.utils.logging.LogUtils;
import com.ordistudios.osapi.utils.position.BlockPosition;

import java.util.Arrays;

public final class ServerboundSignUpdateWrapper extends PacketWrapper {
    private BlockPosition position;
    private boolean frontText;
    private String[] lines;

    public ServerboundSignUpdateWrapper(PacketEvent event) {
        super(event);
    }

    public BlockPosition position() {
        return this.position;
    }

    public void position(BlockPosition position) {
        this.position = position.immutable();
    }

    public boolean frontText() {
        return this.frontText;
    }

    public void frontText(boolean frontText) {
        this.frontText = frontText;
    }

    public String[] lines() {
        return this.lines;
    }

    public void lines(String[] lines) {
        this.lines = lines;
    }

    @Override
    public void write(FriendlyByteBuf out) {
        out.writeBlockPos(this.position);
        if (Version.getServerVersion().isNewerThanOrEqualTo(Version.v1_20_1)) {
            out.writeBoolean(this.frontText);
        }

        for (int i = 0; i < 4; i++) {
            out.writeUTF(this.lines[i]);
        }
    }

    @Override
    public void read(FriendlyByteBuf buf) {
        this.position = buf.readBlockPosition();
        if (Version.getServerVersion().isNewerThanOrEqualTo(Version.v1_20_1)) {
            this.frontText = buf.readBoolean();
        } else {
            this.frontText = true;
        }

        this.lines = new String[4];
        for (int i = 0; i < 4; i++) {
            this.lines[i] = buf.readUTF(384);
        }

        if (FeatureFlags.DEBUG.get()) {
            LogUtils.debug("Read lines from sign: {}", Arrays.toString(this.lines));
        }
    }

    @Override
    public PacketType packetType() {
        return ServerboundPacketTypes.SIGN_UPDATE;
    }
}
