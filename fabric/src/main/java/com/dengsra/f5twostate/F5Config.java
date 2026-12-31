package com.dengsra.f5twostate;

import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Persistent toggle for the two-state F5 cycle.
 * The mod works out of the box; the toggle exists so the player can turn it off
 * (either from the Mod Menu config screen or by editing config/f5twostate.properties).
 */
public final class F5Config {
    private static final Logger LOGGER = LoggerFactory.getLogger("f5twostate");
    private static final String FILE_NAME = "f5twostate.properties";
    private static final String KEY_ENABLED = "enabled";

    private static boolean enabled = true;

    private F5Config() {
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void setEnabled(boolean value) {
        enabled = value;
        save();
    }

    public static void toggle() {
        setEnabled(!enabled);
    }

    public static void load() {
        Path path = configPath();
        if (!Files.exists(path)) {
            enabled = true;
            return;
        }
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(path)) {
            props.load(in);
            enabled = !"false".equalsIgnoreCase(props.getProperty(KEY_ENABLED, "true").trim());
        } catch (IOException e) {
            LOGGER.warn("Could not read {}, keeping the default (enabled)", path, e);
            enabled = true;
        }
    }

    public static void save() {
        Path path = configPath();
        Properties props = new Properties();
        props.setProperty(KEY_ENABLED, Boolean.toString(enabled));
        try {
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            try (OutputStream out = Files.newOutputStream(path)) {
                props.store(out, "F5 Two-State: two-state F5 perspective cycle");
            }
        } catch (IOException e) {
            LOGGER.warn("Could not write {}", path, e);
        }
    }

    private static Path configPath() {
        return FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
    }
}
