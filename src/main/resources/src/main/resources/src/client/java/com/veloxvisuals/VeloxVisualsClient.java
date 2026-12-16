package com.veloxvisuals;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VeloxVisualsClient implements ClientModInitializer {
    public static final String MOD_ID = "velox-visuals";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Velox Visuals initialized");
    }
}
