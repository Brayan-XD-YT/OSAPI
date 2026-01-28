package com.ordistudios.osapi.config;

import com.ordistudios.osapi.config.annotation.ConfigurationPart;

@FunctionalInterface
public interface ConfigurationUpdater {

    <T extends ConfigurationPart> void update(YamlConfiguration<T> config);
}
