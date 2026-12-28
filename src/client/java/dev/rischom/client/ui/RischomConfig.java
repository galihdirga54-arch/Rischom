package dev.rischom.client.ui;

import dev.rischom.core.FeatureDomain;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;
import java.util.Properties;

/** Small, dependency-free persistent settings store for the Control Center. */
final class RischomConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("rischom.properties");
    private static final Map<FeatureDomain, Boolean> ENABLED = new EnumMap<>(FeatureDomain.class);

    static {
        for (FeatureDomain domain : FeatureDomain.values()) ENABLED.put(domain, false);
        load();
    }

    private RischomConfig() { }

    static synchronized boolean isEnabled(FeatureDomain domain) {
        return ENABLED.getOrDefault(domain, false);
    }

    static synchronized void setEnabled(FeatureDomain domain, boolean enabled) {
        ENABLED.put(domain, enabled);
        save();
    }

    private static void load() {
        Properties properties = new Properties();
        if (Files.isRegularFile(FILE)) {
            try (Reader reader = Files.newBufferedReader(FILE)) {
                properties.load(reader);
            } catch (IOException exception) {
                System.err.println("[RISCHOM] Could not read config: " + exception.getMessage());
            }
        }
        for (FeatureDomain domain : FeatureDomain.values()) {
            ENABLED.put(domain, Boolean.parseBoolean(properties.getProperty(domain.name(), "false")));
        }
    }

    private static synchronized void save() {
        Properties properties = new Properties();
        ENABLED.forEach((domain, enabled) -> properties.setProperty(domain.name(), Boolean.toString(enabled)));
        try {
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                properties.store(writer, "RISCHOM Control Center settings");
            }
        } catch (IOException exception) {
            System.err.println("[RISCHOM] Could not save config: " + exception.getMessage());
        }
    }
}
