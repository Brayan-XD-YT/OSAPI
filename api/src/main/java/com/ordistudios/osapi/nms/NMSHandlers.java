package com.ordistudios.osapi.nms;

import com.ordistudios.osapi.OSPlugin;
import com.ordistudios.osapi.utils.Version;
import com.ordistudios.osapi.utils.logging.LogUtils;

public class NMSHandlers {
    private static NMSHandler nmsHandler;

    // Do not mix with innit, bruv!
    private static boolean init(OSPlugin plugin) {
        Version version = Version.getServerVersion();
        if (version == Version.UNKNOWN) {
            LogUtils.warn("Could not load plugin {} due to version mismatch! Found protocol version {} which is unsupported!", plugin.getName(), Version.getProtocolVersion());
            return false;
        }

        if (nmsHandler != null) {
            LogUtils.warn("NMS support has already been enabled!");
            return false;
        }

        try {
            nmsHandler = (NMSHandler) Class.forName("com.ordistudios.osapi.nms.%s.NMSHandler".formatted(version.getNMSVersion())).getConstructor().newInstance();
        } catch (Exception exception) {
            LogUtils.warn("Could not enable NMSHandler due to an internal exception while loading NMSHandler!", exception);
            return false;
        }

        return true;
    }

    public static NMSHandler getNmsHandler() {
        return nmsHandler;
    }

    public static class British {

        public static boolean initialise(OSPlugin plugin) {
            return init(plugin);
        }
    }

    public static class American {

        public static boolean initialize(OSPlugin plugin) {
            return init(plugin);
        }
    }
}
