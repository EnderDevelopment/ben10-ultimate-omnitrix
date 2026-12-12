package com.enderdevelopment.omnicore;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private static final String[] FORMS = {"heatblast", "wildmutt", "diamondhead", "xlr8", "four_arms", "grey_matter", "stinkfly", "ripjaws", "ghostfreak", "cannonbolt"};

    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
                Commands.literal("omni")
                        .then(Commands.literal("help").executes(context -> help(context.getSource())))
                        .then(Commands.literal("forms").executes(context -> forms(context.getSource())))
                        .then(Commands.literal("select").then(Commands.argument("form", StringArgumentType.word()).suggests((context, builder) -> {
                            for (String form : FORMS) builder.suggest(form);
                            return builder.buildFuture();
                        }).executes(context -> select(context.getSource(), StringArgumentType.getString(context, "form")))))
                        .then(Commands.literal("scan").executes(context -> scan(context.getSource())))
                        .then(Commands.literal("goal").executes(context -> goal(context.getSource())))
                        .then(Commands.literal("encounter").executes(context -> encounter(context.getSource())))
        ));
    }

    private static int help(net.minecraft.commands.CommandSourceStack source) {
        source.sendSuccess(() -> Component.literal("OmniCore commands: /omni forms, /omni select <form>, /omni scan, /omni goal, /omni encounter"), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int forms(net.minecraft.commands.CommandSourceStack source) {
        source.sendSuccess(() -> Component.literal("Available variants: heatblast, wildmutt, diamondhead, xlr8, four_arms, grey_matter, stinkfly, ripjaws, ghostfreak, cannonbolt"), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int select(net.minecraft.commands.CommandSourceStack source, String form) {
        for (String valid : FORMS) {
            if (valid.equals(form)) {
                if (source.getPlayer() == null) return 0;
                OmniState.select(source.getPlayer().getUUID(), form);
                source.sendSuccess(() -> Component.literal("Omnitrix form selected: " + form + ". Explore to test its specialty."), false);
                return Command.SINGLE_SUCCESS;
            }
        }
        source.sendFailure(Component.literal("Unknown form. Use /omni forms."));
        return 0;
    }

    private static int scan(net.minecraft.commands.CommandSourceStack source) {
        if (source.getPlayer() == null) return 0;
        source.sendSuccess(() -> Component.literal("Scan complete: frontier biology logged. Current form: " + OmniState.selected(source.getPlayer().getUUID())), false);
        OmniState.markScan(source.getPlayer().getUUID());
        return Command.SINGLE_SUCCESS;
    }

    private static int goal(net.minecraft.commands.CommandSourceStack source) {
        if (source.getPlayer() == null) return 0;
        String goal = OmniState.nextGoal(source.getPlayer().getUUID());
        source.sendSuccess(() -> Component.literal("Mission objective: " + goal), false);
        return Command.SINGLE_SUCCESS;
    }

    private static int encounter(net.minecraft.commands.CommandSourceStack source) {
        if (source.getPlayer() == null) return 0;
        String form = OmniState.selected(source.getPlayer().getUUID());
        int number = OmniState.startEncounter(source.getPlayer().getUUID());
        source.sendSuccess(() -> Component.literal("Encounter #" + number + " started for form " + form + ". Stay together and defeat the hostile wave."), true);
        source.getPlayer().sendSystemMessage(Component.literal("Dynamic fight active: search the nearby frontier for the threat and return after victory."));
        return Command.SINGLE_SUCCESS;
    }
}
