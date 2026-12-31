package dev.nova;

import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nova.properties");

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (Reader in = Files.newBufferedReader(FILE)) {
            p.load(in);
            for (Module m : Module.values())
                m.enabled = Boolean.parseBoolean(p.getProperty(m.name(), String.valueOf(m.enabled)));
        } catch (IOException e) {
            System.err.println("[Nova] Could not load config: " + e);
        }
    }

    public static void save() {
        Properties p = new Properties();
        for (Module m : Module.values()) p.setProperty(m.name(), String.valueOf(m.enabled));
        try (Writer out = Files.newBufferedWriter(FILE)) {
            p.store(out, "Nova Client");
        } catch (IOException e) {
            System.err.println("[Nova] Could not save config: " + e);
        }
    }
}
