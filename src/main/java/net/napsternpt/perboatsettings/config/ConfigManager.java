package net.napsternpt.perboatsettings.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.napsternpt.perboatsettings.PerBoatSettings;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("perboatsettings")
            .resolve("boat-profile.json");

    private static BoatProfile boatProfile = null;

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            PerBoatSettings.LOGGER.info("[PerBoatSettings] No boat profile found. " +
                    "Assign the save keybind in Controls and press it while riding a boat to create one.");
            return;
        }
        try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
            boatProfile = GSON.fromJson(reader, BoatProfile.class);
            PerBoatSettings.LOGGER.info("[PerBoatSettings] Loaded boat profile from config.");
        } catch (IOException e) {
            PerBoatSettings.LOGGER.error("[PerBoatSettings] Failed to load boat profile.", e);
        }
    }

    public static void save() {
        if (boatProfile == null) return;
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(boatProfile, writer);
            }
            PerBoatSettings.LOGGER.info("[PerBoatSettings] Saved boat profile to config.");
        } catch (IOException e) {
            PerBoatSettings.LOGGER.error("[PerBoatSettings] Failed to save boat profile.", e);
        }
    }

    public static BoatProfile getBoatProfile() {
        return boatProfile;
    }

    public static void setBoatProfile(BoatProfile profile) {
        boatProfile = profile;
    }
}
