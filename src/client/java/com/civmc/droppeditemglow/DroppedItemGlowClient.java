package com.civmc.droppeditemglow;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DroppedItemGlowClient implements ClientModInitializer {
    public static final String MOD_ID = "dropped-item-glow";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Dropped Item Glow mod initialized!");
        DroppedItemGlowConfig.load();
    }
}
