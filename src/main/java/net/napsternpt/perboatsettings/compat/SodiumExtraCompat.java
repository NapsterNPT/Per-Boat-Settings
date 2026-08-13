package net.napsternpt.perboatsettings.compat;

import me.flashyreese.mods.sodiumextra.client.SodiumExtraClientMod;
import me.flashyreese.mods.sodiumextra.client.gui.SodiumExtraGameOptions;
import net.napsternpt.perboatsettings.PerBoatSettings;
import net.napsternpt.perboatsettings.config.BoatProfile;

public class SodiumExtraCompat {

    public static void capture(BoatProfile.SodiumExtraSettings s) {
        try {
            SodiumExtraGameOptions opts = SodiumExtraClientMod.options();

            s.animation       = opts.animationSettings.animation;
            s.water           = opts.animationSettings.water;
            s.lava            = opts.animationSettings.lava;
            s.fire            = opts.animationSettings.fire;
            s.portal          = opts.animationSettings.portal;
            s.blockAnimations = opts.animationSettings.blockAnimations;
            s.sculkSensor     = opts.animationSettings.sculkSensor;

            s.particles     = opts.particleSettings.particles;
            s.rainSplash    = opts.particleSettings.rainSplash;
            s.blockBreak    = opts.particleSettings.blockBreak;
            s.blockBreaking = opts.particleSettings.blockBreaking;

            s.sky         = opts.detailSettings.sky;
            s.sun         = opts.detailSettings.sun;
            s.moon        = opts.detailSettings.moon;
            s.stars       = opts.detailSettings.stars;
            s.rainSnow    = opts.detailSettings.rainSnow;
            s.biomeColors = opts.detailSettings.biomeColors;
            s.skyColors   = opts.detailSettings.skyColors;

            s.fogDistance            = opts.renderSettings.fogDistance;
            s.fogStart               = opts.renderSettings.fogStart;
            s.lightUpdates           = opts.renderSettings.lightUpdates;
            s.itemFrame              = opts.renderSettings.itemFrame;
            s.armorStand             = opts.renderSettings.armorStand;
            s.painting               = opts.renderSettings.painting;
            s.piston                 = opts.renderSettings.piston;
            s.beaconBeam             = opts.renderSettings.beaconBeam;
            s.limitBeaconBeamHeight  = opts.renderSettings.limitBeaconBeamHeight;
            s.enchantingTableBook    = opts.renderSettings.enchantingTableBook;
            s.itemFrameNameTag       = opts.renderSettings.itemFrameNameTag;
            s.playerNameTag          = opts.renderSettings.playerNameTag;

            s.showFps             = opts.extraSettings.showFps;
            s.showFPSExtended     = opts.extraSettings.showFPSExtended;
            s.showCoords          = opts.extraSettings.showCoords;
            s.toasts              = opts.extraSettings.toasts;
            s.advancementToast    = opts.extraSettings.advancementToast;
            s.recipeToast         = opts.extraSettings.recipeToast;
            s.systemToast         = opts.extraSettings.systemToast;
            s.tutorialToast       = opts.extraSettings.tutorialToast;
            s.instantSneak        = opts.extraSettings.instantSneak;
            s.cloudHeight         = opts.extraSettings.cloudHeight;
            s.cloudDistance       = opts.extraSettings.cloudDistance;

        } catch (Exception e) {
            PerBoatSettings.LOGGER.warn("[PerBoatSettings] Failed to capture Sodium Extra settings.", e);
        }
    }

    public static void apply(BoatProfile.SodiumExtraSettings s) {
        try {SodiumExtraGameOptions opts = SodiumExtraClientMod.options();

            opts.animationSettings.animation       = s.animation;
            opts.animationSettings.water           = s.water;
            opts.animationSettings.lava            = s.lava;
            opts.animationSettings.fire            = s.fire;
            opts.animationSettings.portal          = s.portal;
            opts.animationSettings.blockAnimations = s.blockAnimations;
            opts.animationSettings.sculkSensor     = s.sculkSensor;

            opts.particleSettings.particles     = s.particles;
            opts.particleSettings.rainSplash    = s.rainSplash;
            opts.particleSettings.blockBreak    = s.blockBreak;
            opts.particleSettings.blockBreaking = s.blockBreaking;

            opts.detailSettings.sky         = s.sky;
            opts.detailSettings.sun         = s.sun;
            opts.detailSettings.moon        = s.moon;
            opts.detailSettings.stars       = s.stars;
            opts.detailSettings.rainSnow    = s.rainSnow;
            opts.detailSettings.biomeColors = s.biomeColors;
            opts.detailSettings.skyColors   = s.skyColors;

            opts.renderSettings.fogDistance           = s.fogDistance;
            opts.renderSettings.fogStart              = s.fogStart;
            opts.renderSettings.lightUpdates          = s.lightUpdates;
            opts.renderSettings.itemFrame             = s.itemFrame;
            opts.renderSettings.armorStand            = s.armorStand;
            opts.renderSettings.painting              = s.painting;
            opts.renderSettings.piston                = s.piston;
            opts.renderSettings.beaconBeam            = s.beaconBeam;
            opts.renderSettings.limitBeaconBeamHeight = s.limitBeaconBeamHeight;
            opts.renderSettings.enchantingTableBook   = s.enchantingTableBook;
            opts.renderSettings.itemFrameNameTag      = s.itemFrameNameTag;
            opts.renderSettings.playerNameTag         = s.playerNameTag;

            opts.extraSettings.showFps          = s.showFps;
            opts.extraSettings.showFPSExtended  = s.showFPSExtended;
            opts.extraSettings.showCoords       = s.showCoords;
            opts.extraSettings.toasts           = s.toasts;
            opts.extraSettings.advancementToast = s.advancementToast;
            opts.extraSettings.recipeToast      = s.recipeToast;
            opts.extraSettings.systemToast      = s.systemToast;
            opts.extraSettings.tutorialToast    = s.tutorialToast;
            opts.extraSettings.instantSneak     = s.instantSneak;
            opts.extraSettings.cloudHeight      = s.cloudHeight;
            opts.extraSettings.cloudDistance    = s.cloudDistance;

        } catch (Exception e) {
            PerBoatSettings.LOGGER.warn("[PerBoatSettings] Failed to apply Sodium Extra settings.", e);
        }
    }
}
