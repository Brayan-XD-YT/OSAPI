package com.ordistudios.osapi.metrics.collectors;

import com.google.gson.JsonArray;

public interface MetricsCollector {

    void collect(JsonArray data);
}
