package com.ordistudios.osapi.database.impl;

import com.ordistudios.osapi.AxPlugin;
import com.ordistudios.osapi.database.DatabaseConfig;
import com.ordistudios.osapi.database.DatabaseType;
import com.zaxxer.hikari.HikariConfig;

public class H2DatabaseType extends DatabaseType {
    private final String relocated;

    public H2DatabaseType() {
        this("org.h2");
    }

    public H2DatabaseType(String relocated) {
        this.relocated = relocated;
    }

    @Override
    public HikariConfig config(DatabaseConfig databaseConfig) {
        HikariConfig config = new HikariConfig();
        config.setDataSourceClassName(this.relocated + ".jdbcx.JdbcDataSource");
        config.addDataSourceProperty("url", "jdbc:h2:./" + AxPlugin.getPlugin(AxPlugin.class).getDataFolder() + "/data");
        config.setMaximumPoolSize(databaseConfig.pool.maximumPoolSize);
        config.setMinimumIdle(databaseConfig.pool.minimumIdle);
        return config;
    }

    @Override
    public String name() {
        return "h2";
    }
}
