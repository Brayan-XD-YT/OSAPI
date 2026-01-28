package com.ordistudios.osapi.metrics;

import com.ordistudios.osapi.OSPlugin;
import com.ordistudios.osapi.config.YamlConfiguration;
import com.ordistudios.osapi.executor.ExceptionReportingScheduledThreadPool;
import com.ordistudios.osapi.metrics.collectors.MetricsCollector;
import com.ordistudios.osapi.metrics.collectors.MetricsCollectorRegistry;
import com.ordistudios.osapi.utils.featureflags.FeatureFlags;
import com.ordistudios.osapi.utils.http.Requests;
import com.ordistudios.osapi.utils.logging.LogUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.bukkit.Bukkit;
import org.yaml.snakeyaml.DumperOptions;

import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class OSMetrics {
    private final MetricsCollectorRegistry registry;
    private final long pluginId;
    private ScheduledExecutorService executorService;
    private final YamlConfiguration<?> metricsConfig;
    private final String pluginName;

    public OSMetrics(OSPlugin plugin, long pluginId) {
        this.pluginId = pluginId;
        this.registry = new MetricsCollectorRegistry(plugin);
        this.pluginName = plugin.getName();

        Path path = plugin.getDataFolder().toPath();
        Path metricsConfigPath = path.getParent().resolve("AxAPI").resolve("metrics.yml");
        this.metricsConfig = YamlConfiguration.of(metricsConfigPath, MetricsConfig.class)
                .withDumperOptions(options -> {
                    options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
                })
                .build();

        this.metricsConfig.load();
    }

    public void start() {
        if (!MetricsConfig.enabled) {
            return;
        }

        if (this.executorService != null) {
            LogUtils.error("Failed to start metrics, as it had already been started!");
            return;
        }

        this.executorService = new ExceptionReportingScheduledThreadPool(0,
                Thread.ofVirtual()
                        .name(this.pluginName + "-AxMetrics-executor")
                        .factory()
        );

        this.executorService.scheduleAtFixedRate(this::submitData, 60_000, 60_000, TimeUnit.MILLISECONDS);
    }

    public void register(MetricsCollector collector) {
        this.registry.register(() -> collector);
    }

    public void cancel() {
        if (this.executorService != null && !this.executorService.isShutdown()) {
            this.executorService.shutdown();
            try {
                this.executorService.awaitTermination(30, TimeUnit.SECONDS);
            } catch (InterruptedException exception) {
                LogUtils.error("An unexpected error occurred while shutting down the metrics executor!", exception);
            }
        }

        this.executorService = null;
    }

    private void submitData() {
        JsonObject obj = new JsonObject();
        obj.addProperty("timestamp", System.currentTimeMillis());
        obj.addProperty("plugin-id", this.pluginId);
        obj.addProperty("port", Bukkit.getPort());

        JsonArray data = new JsonArray();
        for (MetricsCollector collector : this.registry.collectors()) {
            collector.collect(data);
        }
        obj.add("data", data);

        try {
            HttpResponse<String> response = Requests.post("https://metrics.ordistudios.com/api/v1/upload?uuid=" + MetricsConfig.serverUuid.toString(), Map.of("Content-Type", "application/json"), () -> obj);
            UUID previousUUID = MetricsConfig.serverUuid;
            if (response.statusCode() == 425) {
                this.metricsConfig.load();
                if (previousUUID.equals(MetricsConfig.serverUuid)) {
                    MetricsConfig.serverUuid = UUID.randomUUID();
                    this.metricsConfig.save();
                }
                LogUtils.warn("Regenerated server uuid, because it was already in use!");
            } else if (response.statusCode() == 200) {
                if (FeatureFlags.DEBUG.get()) {
                    LogUtils.debug("Sent metrics successfully!");
                }
            }
        } catch (RuntimeException exception) {
            if (FeatureFlags.DEBUG.get()) {
                LogUtils.debug("Caught exception while sending metrics! Body: {}", obj, exception.getCause());
            }
        }
    }
}

