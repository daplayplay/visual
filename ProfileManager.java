package com.example.visuals.config;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class ProfileManager {
    private static final Path PROFILES_DIR = FabricLoader.getInstance().getConfigDir().resolve("visuals_profiles");

    public static void init() {
        try {
            Files.createDirectories(PROFILES_DIR);
        } catch (IOException ignored) {}
    }

    public static List<String> listProfiles() {
        List<String> names = new ArrayList<>();
        try (Stream<Path> stream = Files.list(PROFILES_DIR)) {
            stream.filter(p -> p.toString().endsWith(".json"))
                    .forEach(p -> {
                        String fn = p.getFileName().toString();
                        names.add(fn.substring(0, fn.length() - 5));
                    });
        } catch (IOException ignored) {}
        return names;
    }

    public static void saveProfile(String name) {
        try {
            Files.writeString(PROFILES_DIR.resolve(sanitize(name) + ".json"), VisualsConfig.INSTANCE.toJson());
        } catch (IOException ignored) {}
    }

    public static boolean loadProfile(String name) {
        Path p = PROFILES_DIR.resolve(sanitize(name) + ".json");
        if (!Files.exists(p)) return false;
        try {
            return VisualsConfig.importJson(Files.readString(p));
        } catch (IOException e) {
            return false;
        }
    }

    public static void deleteProfile(String name) {
        try {
            Files.deleteIfExists(PROFILES_DIR.resolve(sanitize(name) + ".json"));
        } catch (IOException ignored) {}
    }

    private static String sanitize(String raw) {
        return raw.replaceAll("[^a-zA-Z0-9_-]", "_");
    }
}
