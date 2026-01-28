package com.ordistudios.osapi.placeholders;

import com.ordistudios.osapi.OSPlugin;
import com.ordistudios.osapi.utils.featureflags.FeatureFlags;
import com.ordistudios.osapi.utils.logging.LogUtils;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;

public class PlaceholderAPIHook extends PlaceholderExpansion {
    private final OSPlugin plugin;

    public PlaceholderAPIHook(OSPlugin plugin) {
        this.plugin = plugin;
    }

    @NotNull
    @Override
    public String getIdentifier() {
        String identifier = FeatureFlags.PLACEHOLDER_API_IDENTIFIER.get();
        if (identifier.isBlank()) {
            String pluginName = this.plugin.getName().toLowerCase(Locale.ENGLISH);
            LogUtils.error("PlaceholderAPI identifier is not set up! Please set it! Defaulting to {}", pluginName);
            return pluginName;
        }

        return identifier;
    }

    @NotNull
    @Override
    public String getAuthor() {
        return "OrdiStudios";
    }

    @NotNull
    @Override
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }

    @Nullable
    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        if (FeatureFlags.DEBUG.get()) {
            LogUtils.debug("Requesting placeholders for {} user, with parameters: {}!", player, params);
        }

        return PlaceholderHandler.parse("%" + params + "%", Player.class, player);
    }

    @Nullable
    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (FeatureFlags.DEBUG.get()) {
            LogUtils.debug("Requesting placeholders for {} user, with parameters: {}!", player, params);
        }

        return PlaceholderHandler.parse("%" + params + "%", OfflinePlayer.class, player);
    }

    @Override
    public @NotNull List<String> getPlaceholders() {
        return PlaceholderHandler.placeholders(FeatureFlags.PLACEHOLDER_API_IDENTIFIER.get());
    }
}
