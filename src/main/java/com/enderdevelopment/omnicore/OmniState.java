package com.enderdevelopment.omnicore;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class OmniState {
    private static final Map<UUID, String> ACTIVE_FORMS = new ConcurrentHashMap<>();
    private static final Map<UUID, Integer> ENCOUNTERS = new ConcurrentHashMap<>();
    private static final Map<UUID, Boolean> SCANNED = new ConcurrentHashMap<>();
    private static final String[] GOALS = {"Find a new biome and use /omni scan.", "Choose a form and start an /omni encounter.", "Complete an encounter with a friend nearby.", "Collect an Omnitrix variant from the frontier."};

    private OmniState() {
    }

    public static void select(UUID player, String form) {
        ACTIVE_FORMS.put(player, form);
    }

    public static String selected(UUID player) {
        return ACTIVE_FORMS.getOrDefault(player, "human");
    }

    public static void markScan(UUID player) {
        SCANNED.put(player, true);
    }

    public static String nextGoal(UUID player) {
        if (!SCANNED.getOrDefault(player, false)) return GOALS[0];
        int encounter = ENCOUNTERS.getOrDefault(player, 0);
        return GOALS[Math.min(encounter + 1, GOALS.length - 1)];
    }

    public static int startEncounter(UUID player) {
        return ENCOUNTERS.merge(player, 1, Integer::sum);
    }
}
