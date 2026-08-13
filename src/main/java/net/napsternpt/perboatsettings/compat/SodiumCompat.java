package net.napsternpt.perboatsettings.compat;

import net.caffeinemc.mods.sodium.client.SodiumClientMod;
import net.caffeinemc.mods.sodium.client.gui.SodiumGameOptions;
import net.napsternpt.perboatsettings.PerBoatSettings;
import net.napsternpt.perboatsettings.config.BoatProfile;

public class SodiumCompat {

    public static void capture(BoatProfile.SodiumSettings s) {
        try {
            SodiumGameOptions opts = SodiumClientMod.options();
            s.weatherQuality             = opts.quality.weatherQuality.name();
            s.leavesQuality              = opts.quality.leavesQuality.name();
            s.enableVignette             = opts.quality.enableVignette;
            s.chunkBuilderThreads        = opts.performance.chunkBuilderThreads;
            s.alwaysDeferChunkUpdates    = opts.performance.alwaysDeferChunkUpdates;
            s.animateOnlyVisibleTextures = opts.performance.animateOnlyVisibleTextures;
            s.useEntityCulling           = opts.performance.useEntityCulling;
            s.useFogOcclusion            = opts.performance.useFogOcclusion;
            s.useBlockFaceCulling        = opts.performance.useBlockFaceCulling;
            s.sortingEnabled             = opts.performance.sortingEnabled;
        } catch (Exception e) {
            PerBoatSettings.LOGGER.warn("[PerBoatSettings] Failed to capture Sodium settings.", e);
        }
    }

    public static void apply(BoatProfile.SodiumSettings s) {
        try {
            SodiumGameOptions opts = SodiumClientMod.options();

            try {
                opts.quality.weatherQuality = SodiumGameOptions.GraphicsQuality.valueOf(s.weatherQuality);
            }
            catch (IllegalArgumentException ignored) {

            }

            try {
                opts.quality.leavesQuality = SodiumGameOptions.GraphicsQuality.valueOf(s.leavesQuality);
            }
            catch (IllegalArgumentException ignored) {

            }

            opts.quality.enableVignette                  = s.enableVignette;
            opts.performance.chunkBuilderThreads         = s.chunkBuilderThreads;
            opts.performance.alwaysDeferChunkUpdates     = s.alwaysDeferChunkUpdates;
            opts.performance.animateOnlyVisibleTextures  = s.animateOnlyVisibleTextures;
            opts.performance.useEntityCulling            = s.useEntityCulling;
            opts.performance.useFogOcclusion             = s.useFogOcclusion;
            opts.performance.useBlockFaceCulling         = s.useBlockFaceCulling;
            opts.performance.sortingEnabled              = s.sortingEnabled;

        } catch (Exception e) {
            PerBoatSettings.LOGGER.warn("[PerBoatSettings] Failed to apply Sodium settings.", e);
        }
    }
}
