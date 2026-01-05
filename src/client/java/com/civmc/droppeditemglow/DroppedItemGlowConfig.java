package com.civmc.droppeditemglow;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DroppedItemGlowConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("dropped-item-glow.json");
    
    private static DroppedItemGlowConfig INSTANCE = new DroppedItemGlowConfig();
    
    // Config options
    public boolean enabled = true;
    public boolean renderThroughBlocks = false;
    
    public static DroppedItemGlowConfig get() {
        return INSTANCE;
    }
    
    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String json = Files.readString(CONFIG_PATH);
                INSTANCE = GSON.fromJson(json, DroppedItemGlowConfig.class);
                if (INSTANCE == null) {
                    INSTANCE = new DroppedItemGlowConfig();
                }
            } catch (IOException e) {
                DroppedItemGlowClient.LOGGER.error("Failed to load config", e);
                INSTANCE = new DroppedItemGlowConfig();
            }
        }
        save();
    }
    
    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(INSTANCE));
        } catch (IOException e) {
            DroppedItemGlowClient.LOGGER.error("Failed to save config", e);
        }
    }
}
