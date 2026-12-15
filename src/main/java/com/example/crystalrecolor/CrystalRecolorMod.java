package com.example.crystalrecolor;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CrystalRecolorMod implements ModInitializer {
    public static final String MOD_ID = "crystalrecolor";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Crystal Recolor loaded.");
    }
}
