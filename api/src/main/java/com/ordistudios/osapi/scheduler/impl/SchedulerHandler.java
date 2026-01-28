package com.ordistudios.osapi.scheduler.impl;

import com.ordistudios.osapi.reflection.ClassUtils;
import com.ordistudios.osapi.scheduler.Scheduler;
import org.bukkit.plugin.java.JavaPlugin;

public class SchedulerHandler {
    private Scheduler scheduler;

    public void init(JavaPlugin plugin) {
        if (ClassUtils.INSTANCE.classExists("io.papermc.paper.threadedregions.RegionizedServer")) {
            try {
                scheduler = (Scheduler) Class.forName("com.ordistudios.osapi.scheduler.impl.FoliaScheduler").getDeclaredConstructor(JavaPlugin.class).newInstance(plugin);
            } catch (Exception exception) {
                scheduler = new BukkitScheduler(plugin);
            }
        } else {
            scheduler = new BukkitScheduler(plugin);
        }
    }

    public Scheduler getScheduler() {
        return scheduler;
    }
}
