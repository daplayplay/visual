package com.example.visuals.color;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class ColorSetting {
    public ColorMode mode = ColorMode.STATIC;
    public int staticColor = 0xFF7C4DFF;
    public int alpha = 255;
    public float speed = 1.0f;
    public List<Integer> gradientStops = new ArrayList<>(List.of(0xFF00D2FF, 0xFF3A7BD5, 0xFF9D50BB));

    public ColorSetting() {}

    public ColorSetting(int staticColor) {
        this.staticColor = staticColor;
    }

    public int resolve(float offset) {
        float time = (System.currentTimeMillis() % 100000L) / 1000.0f * speed + offset;
        int rgb = switch (mode) {
            case STATIC -> staticColor & 0x00FFFFFF;
            case RAINBOW -> Color.HSBtoRGB((time * 0.2f) % 1.0f, 0.8f, 1.0f) & 0x00FFFFFF;
            case GRADIENT -> sampleGradient(time * 0.25f);
        };
        return ((alpha & 0xFF) << 24) | rgb;
    }

    public String toHex() {
        return String.format("#%06X", staticColor & 0x00FFFFFF);
    }

    public void fromHex(String hex) {
        String clean = hex.trim().replace("#", "");
        if (clean.length() == 6) {
            try {
                this.staticColor = 0xFF000000 | Integer.parseInt(clean, 16);
            } catch (NumberFormatException ignored) {}
        }
    }

    private int sampleGradient(float t) {
        if (gradientStops.isEmpty()) return 0xFFFFFF;
        if (gradientStops.size() == 1) return gradientStops.get(0) & 0x00FFFFFF;
        float pos = Math.abs(t % 1.0f) * (gradientStops.size() - 1);
        int i0 = (int) Math.floor(pos);
        int i1 = Math.min(i0 + 1, gradientStops.size() - 1);
        float frac = pos - i0;
        return lerpColor(gradientStops.get(i0), gradientStops.get(i1), frac) & 0x00FFFFFF;
    }

    public static int lerpColor(int c0, int c1, float t) {
        int r0 = (c0 >> 16) & 0xFF, g0 = (c0 >> 8) & 0xFF, b0 = c0 & 0xFF;
        int r1 = (c1 >> 16) & 0xFF, g1 = (c1 >> 8) & 0xFF, b1 = c1 & 0xFF;
        int r = (int) (r0 + (r1 - r0) * t);
        int g = (int) (g0 + (g1 - g0) * t);
        int b = (int) (b0 + (b1 - b0) * t);
        return (r << 16) | (g << 8) | b;
    }
}
