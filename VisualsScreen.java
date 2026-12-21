package com.example.visuals.gui;

import com.example.visuals.color.ColorMode;
import com.example.visuals.config.ProfileManager;
import com.example.visuals.config.VisualsConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

import java.util.List;

public class VisualsScreen extends Screen {
    private static final String[] CATEGORIES = {
            "General", "View Model", "Sky", "Glint", "Particles", "World", "HUD", "Colors", "Animations", "Profiles"
    };

    private final Screen parent;
    private int selectedCategory = 0;
    private float openProgress = 0.0f;
    private TextFieldWidget searchField;
    private TextFieldWidget profileField;

    public VisualsScreen(Screen parent) {
        super(Text.literal("Visuals"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearChildren();
        int panelW = Math.min(620, this.width - 40);
        int panelH = Math.min(360, this.height - 40);
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        // Search box
        this.searchField = new TextFieldWidget(this.textRenderer, left + panelW - 150, top + 10, 136, 18, Text.literal("Search"));
        this.searchField.setPlaceholder(Text.literal("Search settings..."));
        addDrawableChild(this.searchField);

        // Sidebar categories
        int catY = top + 40;
        for (int i = 0; i < CATEGORIES.length; i++) {
            final int idx = i;
            addDrawableChild(ButtonWidget.builder(Text.literal(CATEGORIES[i]), btn -> {
                this.selectedCategory = idx;
                this.init();
            }).dimensions(left + 10, catY + i * 28, 110, 22).build());
        }

        // Content controls
        VisualsConfig cfg = VisualsConfig.INSTANCE;
        int cx = left + 135;
        int cy = top + 44;

        switch (selectedCategory) {
            case 0 -> { // General
                addToggle(cx, cy, "Mod Enabled", cfg.enabled, v -> cfg.enabled = v);
                addToggle(cx, cy + 28, "Smooth Animations", cfg.smoothAnimations, v -> cfg.smoothAnimations = v);
                addDrawableChild(ButtonWidget.builder(Text.literal("Save Config"), btn -> VisualsConfig.save())
                        .dimensions(cx, cy + 64, 140, 22).build());
            }
            case 1 -> { // View Model
                addToggle(cx, cy, "View Model Enabled", cfg.viewModelEnabled, v -> cfg.viewModelEnabled = v);
                addStep(cx, cy + 28, "Main X: " + fmt(cfg.mainX), () -> cfg.mainX -= 0.05f, () -> cfg.mainX += 0.05f);
                addStep(cx, cy + 56, "Main Y: " + fmt(cfg.mainY), () -> cfg.mainY -= 0.05f, () -> cfg.mainY += 0.05f);
                addStep(cx, cy + 84, "Main Scale: " + fmt(cfg.mainScale), () -> cfg.mainScale = Math.max(0.2f, cfg.mainScale - 0.1f), () -> cfg.mainScale = Math.min(2.5f, cfg.mainScale + 0.1f));
                addStep(cx, cy + 112, "Shield Y: " + fmt(cfg.shieldYOffset), () -> cfg.shieldYOffset -= 0.05f, () -> cfg.shieldYOffset += 0.05f);
            }
            case 2 -> { // Sky
                addToggle(cx, cy, "Custom Sky", cfg.skyEnabled, v -> cfg.skyEnabled = v);
                addToggle(cx, cy + 28, "Stars", cfg.customStars, v -> cfg.customStars = v);
                addToggle(cx, cy + 56, "Shooting Stars", cfg.shootingStars, v -> cfg.shootingStars = v);
                addToggle(cx, cy + 84, "Overworld Sky", cfg.skyOverworld, v -> cfg.skyOverworld = v);
                addToggle(cx, cy + 112, "End Sky", cfg.skyEnd, v -> cfg.skyEnd = v);
            }
            case 3 -> { // Glint
                addToggle(cx, cy, "Custom Glint", cfg.glintEnabled, v -> cfg.glintEnabled = v);
                addStep(cx, cy + 28, "Speed: " + fmt(cfg.glintSpeed), () -> cfg.glintSpeed = Math.max(0.1f, cfg.glintSpeed - 0.2f), () -> cfg.glintSpeed += 0.2f);
                addStep(cx, cy + 56, "Alpha: " + fmt(cfg.glintAlpha), () -> cfg.glintAlpha = Math.max(0f, cfg.glintAlpha - 0.1f), () -> cfg.glintAlpha = Math.min(1f, cfg.glintAlpha + 0.1f));
                addDrawableChild(ButtonWidget.builder(Text.literal("Mode: " + cfg.glintColor.mode), btn -> {
                    ColorMode[] modes = ColorMode.values();
                    cfg.glintColor.mode = modes[(cfg.glintColor.mode.ordinal() + 1) % modes.length];
                    init();
                }).dimensions(cx, cy + 84, 180, 22).build());
            }
            case 4 -> { // Particles
                addToggle(cx, cy, "Custom Particles", cfg.particlesEnabled, v -> cfg.particlesEnabled = v);
                addDrawableChild(ButtonWidget.builder(Text.literal("Style: " + cfg.particleStyle), btn -> {
                    VisualsConfig.ParticleStyle[] s = VisualsConfig.ParticleStyle.values();
                    cfg.particleStyle = s[(cfg.particleStyle.ordinal() + 1) % s.length];
                    init();
                }).dimensions(cx, cy + 28, 180, 22).build());
                addStep(cx, cy + 56, "Count: " + cfg.particleCount, () -> cfg.particleCount = Math.max(1, cfg.particleCount - 2), () -> cfg.particleCount = Math.min(64, cfg.particleCount + 2));
            }
            case 5 -> { // World
                addToggle(cx, cy, "World Visuals", cfg.worldEnabled, v -> cfg.worldEnabled = v);
                addToggle(cx, cy + 28, "Custom Fog", cfg.customFog, v -> cfg.customFog = v);
                addToggle(cx, cy + 56, "Custom Time", cfg.customTimeEnabled, v -> cfg.customTimeEnabled = v);
                addStep(cx, cy + 84, "Time: " + cfg.customTime, () -> cfg.customTime = (cfg.customTime - 1000 + 24000) % 24000, () -> cfg.customTime = (cfg.customTime + 1000) % 24000);
            }
            case 6 -> { // HUD
                addToggle(cx, cy, "Custom HUD", cfg.hudEnabled, v -> cfg.hudEnabled = v);
                addToggle(cx, cy + 28, "Custom Crosshair", cfg.customCrosshair, v -> cfg.customCrosshair = v);
                addToggle(cx, cy + 56, "Dynamic Crosshair", cfg.dynamicCrosshair, v -> cfg.dynamicCrosshair = v);
                addStep(cx, cy + 84, "Opacity: " + fmt(cfg.hudOpacity), () -> cfg.hudOpacity = Math.max(0.1f, cfg.hudOpacity - 0.1f), () -> cfg.hudOpacity = Math.min(1f, cfg.hudOpacity + 0.1f));
            }
            case 7 -> { // Colors
                addDrawableChild(ButtonWidget.builder(Text.literal("Open Color Editor (Glint)"), btn ->
                        this.client.setScreen(new ColorEditorScreen(this, cfg.glintColor)))
                        .dimensions(cx, cy, 210, 22).build());
                addDrawableChild(ButtonWidget.builder(Text.literal("Open Color Editor (Sky Top)"), btn ->
                        this.client.setScreen(new ColorEditorScreen(this, cfg.skyTopColor)))
                        .dimensions(cx, cy + 28, 210, 22).build());
                addDrawableChild(ButtonWidget.builder(Text.literal("Open Color Editor (Crosshair)"), btn ->
                        this.client.setScreen(new ColorEditorScreen(this, cfg.crosshairColor)))
                        .dimensions(cx, cy + 56, 210, 22).build());
                addDrawableChild(ButtonWidget.builder(Text.literal("Open Color Editor (Fog)"), btn ->
                        this.client.setScreen(new ColorEditorScreen(this, cfg.fogColor)))
                        .dimensions(cx, cy + 84, 210, 22).build());
            }
            case 8 -> { // Animations
                addStep(cx, cy, "GUI Anim Speed: " + fmt(cfg.guiAnimationSpeed), () -> cfg.guiAnimationSpeed = Math.max(0.2f, cfg.guiAnimationSpeed - 0.2f), () -> cfg.guiAnimationSpeed += 0.2f);
                addStep(cx, cy + 28, "Swing Speed: " + fmt(cfg.swingSpeed), () -> cfg.swingSpeed = Math.max(0.2f, cfg.swingSpeed - 0.2f), () -> cfg.swingSpeed += 0.2f);
            }
            case 9 -> { // Profiles
                this.profileField = new TextFieldWidget(this.textRenderer, cx, cy, 150, 20, Text.literal("Profile"));
                this.profileField.setText("default");
                addDrawableChild(this.profileField);
                addDrawableChild(ButtonWidget.builder(Text.literal("Save"), btn -> {
                    ProfileManager.saveProfile(profileField.getText());
                    init();
                }).dimensions(cx + 158, cy, 60, 20).build());
                List<String> list = ProfileManager.listProfiles();
                for (int i = 0; i < Math.min(6, list.size()); i++) {
                    String name = list.get(i);
                    addDrawableChild(ButtonWidget.builder(Text.literal("Load: " + name), btn -> {
                        ProfileManager.loadProfile(name);
                        init();
                    }).dimensions(cx, cy + 32 + i * 24, 150, 20).build());
                    addDrawableChild(ButtonWidget.builder(Text.literal("X"), btn -> {
                        ProfileManager.deleteProfile(name);
                        init();
                    }).dimensions(cx + 158, cy + 32 + i * 24, 24, 20).build());
                }
            }
        }
    }

    private void addToggle(int x, int y, String label, boolean state, java.util.function.Consumer<Boolean> setter) {
        String text = label + ": " + (state ? "§aON" : "§cOFF");
        addDrawableChild(ButtonWidget.builder(Text.literal(text), btn -> {
            setter.accept(!state);
            VisualsConfig.save();
            init();
        }).dimensions(x, y, 220, 22).build());
    }

    private void addStep(int x, int y, String label, Runnable dec, Runnable inc) {
        addDrawableChild(ButtonWidget.builder(Text.literal("-"), btn -> {
            dec.run();
            VisualsConfig.save();
            init();
        }).dimensions(x, y, 24, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal(label), btn -> {}).dimensions(x + 28, y, 164, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("+"), btn -> {
            inc.run();
            VisualsConfig.save();
            init();
        }).dimensions(x + 196, y, 24, 22).build());
    }

    private String fmt(float v) {
        return String.format("%.2f", v);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (VisualsConfig.INSTANCE.smoothAnimations && openProgress < 1.0f) {
            openProgress = Math.min(1.0f, openProgress + delta * 0.15f * VisualsConfig.INSTANCE.guiAnimationSpeed);
        } else {
            openProgress = 1.0f;
        }

        int panelW = Math.min(620, this.width - 40);
        int panelH = Math.min(360, this.height - 40);
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        // Dark translucent backdrop
        int bgAlpha = (int) (215 * openProgress);
        context.fill(0, 0, this.width, this.height, ((int)(100 * openProgress) << 24) | 0x05070B);
        context.fill(left, top, left + panelW, top + panelH, (bgAlpha << 24) | 0x12151E);
        context.fill(left, top, left + panelW, top + 2, VisualsConfig.INSTANCE.glintColor.resolve(0));
        context.drawTextWithShadow(this.textRenderer, "Visuals Mod — " + CATEGORIES[selectedCategory], left + 12, top + 14, 0xFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        VisualsConfig.save();
        this.client.setScreen(parent);
    }
}
