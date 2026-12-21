package com.example.visuals.gui;

import com.example.visuals.color.ColorMode;
import com.example.visuals.color.ColorSetting;
import com.example.visuals.config.VisualsConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class ColorEditorScreen extends Screen {
    private final Screen parent;
    private final ColorSetting setting;
    private TextFieldWidget hexField;

    public ColorEditorScreen(Screen parent, ColorSetting setting) {
        super(Text.literal("Color Editor"));
        this.parent = parent;
        this.setting = setting;
    }

    @Override
    protected void init() {
        int cx = this.width / 2 - 100;
        int cy = this.height / 2 - 70;

        this.hexField = new TextFieldWidget(this.textRenderer, cx, cy, 130, 20, Text.literal("HEX"));
        this.hexField.setText(setting.toHex());
        addDrawableChild(this.hexField);

        addDrawableChild(ButtonWidget.builder(Text.literal("Apply HEX"), btn -> {
            setting.fromHex(hexField.getText());
            VisualsConfig.save();
        }).dimensions(cx + 138, cy, 75, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Mode: " + setting.mode), btn -> {
            ColorMode[] modes = ColorMode.values();
            setting.mode = modes[(setting.mode.ordinal() + 1) % modes.length];
            VisualsConfig.save();
            init();
        }).dimensions(cx, cy + 30, 213, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Speed -"), btn -> setting.speed = Math.max(0.1f, setting.speed - 0.2f))
                .dimensions(cx, cy + 60, 102, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Speed +"), btn -> setting.speed += 0.2f)
                .dimensions(cx + 111, cy + 60, 102, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), btn -> close())
                .dimensions(cx, cy + 120, 213, 22).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xCC0D1017);
        int cx = this.width / 2 - 100;
        int cy = this.height / 2 - 70;
        context.drawTextWithShadow(this.textRenderer, "Color Editor", cx, cy - 20, 0xFFFFFF);
        // Live color preview bar
        context.fill(cx, cy + 90, cx + 213, cy + 112, setting.resolve(0));
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        VisualsConfig.save();
        this.client.setScreen(parent);
    }
}
