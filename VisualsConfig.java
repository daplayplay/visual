package com.example.visuals.config;

import com.example.visuals.color.ColorSetting;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class VisualsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("visuals.json");

    public static VisualsConfig INSTANCE = new VisualsConfig();

    // General
    public boolean enabled = true;
    public boolean smoothAnimations = true;
    public float guiAnimationSpeed = 1.0f;

    // 1. View Model
    public boolean viewModelEnabled = false;
    public float mainX = 0f, mainY = 0f, mainZ = 0f;
    public float mainRotX = 0f, mainRotY = 0f, mainRotZ = 0f;
    public float mainScale = 1.0f;
    public float offX = 0f, offY = 0f, offZ = 0f;
    public float offRotX = 0f, offRotY = 0f, offRotZ = 0f;
    public float offScale = 1.0f;
    public float shieldYOffset = 0f;
    public float swingSpeed = 1.0f;

    // 2. Sky
    public boolean skyEnabled = false;
    public SkyPreset skyPreset = SkyPreset.GRADIENT;
    public boolean customStars = true;
    public boolean shootingStars = true;
    public boolean customClouds = true;
    public float skyIntensity = 1.0f;
    public float skyAlpha = 0.85f;
    public ColorSetting skyTopColor = new ColorSetting(0xFF0D1B2A);
    public ColorSetting skyHorizonColor = new ColorSetting(0xFF415A77);
    public boolean skyOverworld = true;
    public boolean skyNether = false;
    public boolean skyEnd = true;

    // 3. Glint
    public boolean glintEnabled = false;
    public float glintSpeed = 1.0f;
    public float glintIntensity = 1.0f;
    public float glintAlpha = 0.75f;
    public float glintDirection = 45.0f;
    public ColorSetting glintColor = new ColorSetting(0xFFB388FF);

    // 4. Particles
    public boolean particlesEnabled = false;
    public ParticleStyle particleStyle = ParticleStyle.SPARK;
    public float particleSize = 1.0f;
    public float particleSpeed = 1.0f;
    public int particleCount = 12;
    public ColorSetting particleColor = new ColorSetting(0xFF00E5FF);

    // 5. World Visuals
    public boolean worldEnabled = false;
    public boolean customFog = false;
    public float fogDensity = 1.0f;
    public ColorSetting fogColor = new ColorSetting(0xFF6B7C93);
    public boolean customTimeEnabled = false;
    public long customTime = 6000L;
    public boolean customWeather = false;
    public WeatherMode weatherMode = WeatherMode.CLEAR;
    public boolean customSunMoon = true;
    public ColorSetting waterColor = new ColorSetting(0xFF3F76E4);
    public ColorSetting foliageColor = new ColorSetting(0xFF48B518);

    // 6. HUD Visuals
    public boolean hudEnabled = true;
    public boolean customCrosshair = false;
    public CrosshairShape crosshairShape = CrosshairShape.CROSS;
    public float crosshairSize = 5.0f;
    public float crosshairThickness = 1.5f;
    public boolean dynamicCrosshair = true;
    public ColorSetting crosshairColor = new ColorSetting(0xFFFFFFFF);
    public boolean customHotbar = true;
    public boolean customXpBar = true;
    public boolean customBossBar = true;
    public boolean customScoreboard = true;
    public float hudOpacity = 0.8f;

    public enum SkyPreset { CUSTOM, GRADIENT, RGB, SUNSET, NIGHT, NEBULA }
    public enum ParticleStyle { HEART, STAR, SPARK, CRITICAL, TOTEM }
    public enum WeatherMode { CLEAR, RAIN, THUNDER }
    public enum CrosshairShape { CROSS, DOT, CIRCLE, DIAMOND }

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String json = Files.readString(CONFIG_PATH);
                VisualsConfig loaded = GSON.fromJson(json, VisualsConfig.class);
                if (loaded != null) {
                    INSTANCE = loaded;
                }
            } catch (IOException ignored) {}
        } else {
            save();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(INSTANCE));
        } catch (IOException ignored) {}
    }

    public String toJson() {
        return GSON.toJson(this);
    }

    public static boolean importJson(String json) {
        try {
            VisualsConfig parsed = GSON.fromJson(json, VisualsConfig.class);
            if (parsed != null) {
                INSTANCE = parsed;
                save();
                return true;
            }
        } catch (Exception ignored) {}
        return false;
    }
}
