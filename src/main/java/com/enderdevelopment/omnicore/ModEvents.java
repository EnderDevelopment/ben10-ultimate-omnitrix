package com.enderdevelopment.omnicore;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;

public final class ModEvents {
    private ModEvents() {
    }

    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            handler.getPlayer().sendSystemMessage(Component.literal("[OmniCore] Frontier Protocol online. Use /omni help to begin."));
            handler.getPlayer().sendSystemMessage(Component.literal("[OmniCore] Explore, select an alien form, and start a fight event with your crew."));
        });
    }
}
