package com.yourenotalone.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.world.events.EventContext;
import com.yourenotalone.world.events.EventHandler;
import com.yourenotalone.world.events.stuff.EventIdentity;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.util.Locale;

@EventBusSubscriber(modid = YoureNotAlone.MODID)
public class ModCommands {
    private static final SimpleCommandExceptionType UNKNOWN_EVENT = new SimpleCommandExceptionType(Component.literal("No such event exists"));
    private ModCommands() {}

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(
                Commands.literal("yna")
                        .requires(source -> source.hasPermission(4))
                        .then(Commands.literal("forceevent")
                                .then(Commands.argument("event", StringArgumentType.word())
                                        .suggests(ModCommands::suggestEvents)
                                        .executes(ModCommands::forceEvent)))
        );
    }

    private static java.util.concurrent.CompletableFuture<com.mojang.brigadier.suggestion.Suggestions> suggestEvents(
            CommandContext<CommandSourceStack> context,
            com.mojang.brigadier.suggestion.SuggestionsBuilder builder) {

        String remaining = builder.getRemainingLowerCase();
        for (EventIdentity event : EventHandler.all()) {
            String id = event.id().getPath();
            if (id.toLowerCase(Locale.ROOT).startsWith(remaining)) {
                builder.suggest(id, Component.literal(event.id().toString()));
            }
        }
        return builder.buildFuture();
    }

    private static int forceEvent(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        String wanted = StringArgumentType.getString(context, "event");

        EventIdentity picked = null;
        for (EventIdentity event : EventHandler.all()) {
            if (event.id().getPath().equals(wanted) || event.id().toString().equals(wanted)) {
                picked = event;
                break;
            }
        }

        if (picked == null) {
            throw UNKNOWN_EVENT.create();
        }

        CommandSourceStack source = context.getSource();
        ServerLevel level = source.getLevel();
        picked.execute(new EventContext(source.getServer(), level, level.getRandom()));

        EventIdentity finalPicked = picked;
        source.sendSuccess(() -> Component.literal("Forced event " + finalPicked.id()), true);
        return 1;
    }
}
