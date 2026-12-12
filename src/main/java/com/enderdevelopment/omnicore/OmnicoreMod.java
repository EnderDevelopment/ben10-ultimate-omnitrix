package com.enderdevelopment.omnicore;

import net.fabricmc.api.ModInitializer;

public class OmnicoreMod implements ModInitializer {
    public static final String MOD_ID = "omnicore";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
