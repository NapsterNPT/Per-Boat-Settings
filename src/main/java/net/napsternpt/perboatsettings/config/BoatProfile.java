package net.napsternpt.perboatsettings.config;

public class BoatProfile {

    public VanillaSettings vanilla = new VanillaSettings();
    public SodiumSettings sodium = new SodiumSettings();
    public SodiumExtraSettings sodiumExtra = new SodiumExtraSettings();

    // ─────────────────────────────────────────────────────────────────────
    // Vanilla
    // ─────────────────────────────────────────────────────────────────────

    public static class VanillaSettings {
        public int fov = 70;
        public String perspective = "FIRST_PERSON";
        public double mouseSensitivity = 0.5;
        public int viewDistance = 12;
        public int simulationDistance = 12;
        public double entityDistanceScaling = 1.0;
        public double gamma = 0.5;
        public boolean smoothCamera = false;
        public boolean bobView = true;
        public String cloudRenderMode = "FANCY";
        public String graphicsMode = "FANCY";
        public String particles = "ALL";
        public int mipmapLevels = 4;
        public boolean ambientOcclusion = true;
        public boolean entityShadows = true;
    }

    public static class SodiumSettings {
        public String weatherQuality = "DEFAULT";
        public String leavesQuality = "DEFAULT";
        public boolean enableVignette = true;
        public int chunkBuilderThreads = 0;
        public boolean alwaysDeferChunkUpdates = true;
        public boolean animateOnlyVisibleTextures = true;
        public boolean useEntityCulling = true;
        public boolean useFogOcclusion = true;
        public boolean useBlockFaceCulling = true;
        public boolean sortingEnabled = true;
    }

    public static class SodiumExtraSettings {
        public boolean animation = true;
        public boolean water = true;
        public boolean lava = true;
        public boolean fire = true;
        public boolean portal = true;
        public boolean blockAnimations = true;
        public boolean sculkSensor = true;

        public boolean particles = true;
        public boolean rainSplash = true;
        public boolean blockBreak = true;
        public boolean blockBreaking = true;

        public boolean sky = true;
        public boolean sun = true;
        public boolean moon = true;
        public boolean stars = true;
        public boolean rainSnow = true;
        public boolean biomeColors = true;
        public boolean skyColors = true;

        public int fogDistance = 0;
        public int fogStart = 100;
        public boolean lightUpdates = true;
        public boolean itemFrame = true;
        public boolean armorStand = true;
        public boolean painting = true;
        public boolean piston = true;
        public boolean beaconBeam = true;
        public boolean limitBeaconBeamHeight = false;
        public boolean enchantingTableBook = true;
        public boolean itemFrameNameTag = true;
        public boolean playerNameTag = true;

        public boolean showFps = false;
        public boolean showFPSExtended = true;
        public boolean showCoords = false;
        public boolean toasts = true;
        public boolean advancementToast = true;
        public boolean recipeToast = true;
        public boolean systemToast = true;
        public boolean tutorialToast = true;
        public boolean instantSneak = false;
        public int cloudHeight = 192;
        public int cloudDistance = 100;
    }
}
