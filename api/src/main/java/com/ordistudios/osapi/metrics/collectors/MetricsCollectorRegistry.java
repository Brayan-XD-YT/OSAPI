package com.ordistudios.osapi.metrics.collectors;

import com.ordistudios.osapi.AxPlugin;
import com.ordistudios.osapi.metrics.collectors.implementation.CPUModelMetricsCollector;
import com.ordistudios.osapi.metrics.collectors.implementation.JavaVersionMetricsCollector;
import com.ordistudios.osapi.metrics.collectors.implementation.MinecraftVersionMetricsCollector;
import com.ordistudios.osapi.metrics.collectors.implementation.OnlineModeMetricsCollector;
import com.ordistudios.osapi.metrics.collectors.implementation.OnlinePlayersMetricsCollector;
import com.ordistudios.osapi.metrics.collectors.implementation.OperatingSystemMetricsCollector;
import com.ordistudios.osapi.metrics.collectors.implementation.PluginVersionMetricsCollector;
import com.ordistudios.osapi.metrics.collectors.implementation.ServerSoftwareMetricsCollector;
import com.ordistudios.osapi.utils.logging.LogUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

public final class MetricsCollectorRegistry {
    private final List<MetricsCollector> collectors = new ArrayList<>();

    public MetricsCollectorRegistry(AxPlugin plugin) {
        register(JavaVersionMetricsCollector::new);
        register(MinecraftVersionMetricsCollector::new);
        register(OnlinePlayersMetricsCollector::new);
        register(() -> new PluginVersionMetricsCollector(plugin));
        register(ServerSoftwareMetricsCollector::new);
        register(OnlineModeMetricsCollector::new);

        try {
            Object systemInfo = Class.forName("oshi.SystemInfo").getDeclaredConstructor().newInstance();
            register(() -> new CPUModelMetricsCollector(systemInfo));
            register(() -> new OperatingSystemMetricsCollector(systemInfo));
        } catch (Exception exception) {
            LogUtils.error("Failed to get systeminfo!", exception);
        }
    }

    public void register(Supplier<MetricsCollector> collector) {
        try {
            MetricsCollector metricsCollector = collector.get();
            this.collectors.add(metricsCollector);
        } catch (Exception exception) {
            LogUtils.error("Failed to initialize collector!");
        }
    }

    public List<MetricsCollector> collectors() {
        return Collections.unmodifiableList(this.collectors);
    }
}
