package net.napsternpt.perboatsettings.handler;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GraphicsMode;
import net.minecraft.client.option.Perspective;
import net.minecraft.particle.ParticlesMode;
import net.napsternpt.perboatsettings.PerBoatSettings;
import net.napsternpt.perboatsettings.compat.SodiumCompat;
import net.napsternpt.perboatsettings.compat.SodiumExtraCompat;
import net.napsternpt.perboatsettings.config.BoatProfile;
import net.napsternpt.perboatsettings.config.ConfigManager;

public class BoatSettingsHandler {
    private static boolean wasInBoat = false;
    private static BoatProfile preBoatSnapshot = null;

    public static void tick(MinecraftClient client, boolean inBoat) {
        if (inBoat && !wasInBoat) {
            onMountBoat(client);
        } else if (!inBoat && wasInBoat) {
            onDismountBoat(client);
        }
        wasInBoat = inBoat;
    }

    public static void saveCurrentAsBoatProfile(MinecraftClient client) {
        BoatProfile profile = captureSettings(client);
        ConfigManager.setBoatProfile(profile);
        ConfigManager.save();
    }

    private static void onMountBoat(MinecraftClient client) {
        BoatProfile boatProfile = ConfigManager.getBoatProfile();
        if (boatProfile == null) {
            PerBoatSettings.LOGGER.info("[PerBoatSettings] No boat profile configured yet. " +
                    "Press the save keybind while on a boat to create one.");
            return;
        }
        preBoatSnapshot = captureSettings(client);
        applySettings(client, boatProfile);
        PerBoatSettings.LOGGER.info("[PerBoatSettings] Applied boat settings.");
    }

    private static void onDismountBoat(MinecraftClient client) {
        if (preBoatSnapshot == null) return;
        applySettings(client, preBoatSnapshot);
        preBoatSnapshot = null;
        PerBoatSettings.LOGGER.info("[PerBoatSettings] Restored pre-boat settings.");
    }

    private static BoatProfile captureSettings(MinecraftClient client) {
        BoatProfile profile = new BoatProfile();
        captureVanilla(client, profile.vanilla);
        if (FabricLoader.getInstance().isModLoaded("sodium")) {
            SodiumCompat.capture(profile.sodium);
        }
        if (FabricLoader.getInstance().isModLoaded("sodium-extra")) {
            SodiumExtraCompat.capture(profile.sodiumExtra);
        }
        return profile;
    }

    private static void applySettings(MinecraftClient client, BoatProfile profile) {
        applyVanilla(client, profile.vanilla);
        if (FabricLoader.getInstance().isModLoaded("sodium")) {
            SodiumCompat.apply(profile.sodium);
        }
        if (FabricLoader.getInstance().isModLoaded("sodium-extra")) {
            SodiumExtraCompat.apply(profile.sodiumExtra);
        }
    }

    private static void captureVanilla(MinecraftClient client, BoatProfile.VanillaSettings s) {
        s.fov               = client.options.getFov().getValue();
        s.perspective       = client.options.perspective.name();
        s.mouseSensitivity  = client.options.getMouseSensitivity().getValue();
        s.viewDistance      = client.options.getViewDistance().getValue();
        s.simulationDistance = client.options.getSimulationDistance().getValue();
        s.entityDistanceScaling = client.options.getEntityDistanceScaling().getValue();
        s.gamma             = client.options.getGamma().getValue();
        s.smoothCamera      = client.options.smoothCameraEnabled;
        s.bobView           = client.options.getBobView().getValue();
        s.cloudRenderMode   = client.options.getCloudRenderMode().getValue().name();
        s.graphicsMode      = client.options.getGraphicsMode().getValue().name();
        s.particles         = client.options.getParticles().getValue().name();
        s.mipmapLevels      = client.options.getMipmapLevels().getValue();
        s.ambientOcclusion  = client.options.getAo().getValue();
        s.entityShadows     = client.options.getEntityShadows().getValue();
        s.maxFps            = client.options.getMaxFps().getValue();
    }

    private static void applyVanilla(MinecraftClient client, BoatProfile.VanillaSettings s) {
        client.options.getFov().setValue(s.fov);

        try { client.options.perspective = Perspective.valueOf(s.perspective); }
        catch (IllegalArgumentException ignored) { }

        client.options.getMouseSensitivity().setValue(s.mouseSensitivity);
        client.options.getViewDistance().setValue(s.viewDistance);
        client.options.getSimulationDistance().setValue(s.simulationDistance);
        client.options.getEntityDistanceScaling().setValue(s.entityDistanceScaling);
        client.options.getGamma().setValue(s.gamma);
        client.options.smoothCameraEnabled = s.smoothCamera;
        client.options.getBobView().setValue(s.bobView);

        try { client.options.getCloudRenderMode().setValue(CloudRenderMode.valueOf(s.cloudRenderMode)); }
        catch (IllegalArgumentException ignored) { }

        try { client.options.getGraphicsMode().setValue(GraphicsMode.valueOf(s.graphicsMode)); }
        catch (IllegalArgumentException ignored) { }

        try { client.options.getParticles().setValue(ParticlesMode.valueOf(s.particles)); }
        catch (IllegalArgumentException ignored) { }

        client.options.getMipmapLevels().setValue(s.mipmapLevels);
        client.options.getAo().setValue(s.ambientOcclusion);
        client.options.getEntityShadows().setValue(s.entityShadows);
        client.options.getMaxFps().setValue(s.maxFps);
    }
}
