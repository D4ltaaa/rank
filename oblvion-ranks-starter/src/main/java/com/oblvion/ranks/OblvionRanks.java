package com.oblvion.ranks;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class OblvionRanks implements ModInitializer {
    private static final Map<UUID, String> RANKS = new ConcurrentHashMap<>();
    private static final Map<UUID, String> NICKS = new ConcurrentHashMap<>();
    private static final String[] VALID_RANKS = {"Owner", "YouTuber", "Content Creator", "Admin", "Moderator", "VIP", "Member"};

    @Override public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("obmyrank").executes(ctx -> {
                ServerPlayer player = ctx.getSource().getPlayerOrException();
                String rank = RANKS.getOrDefault(player.getUUID(), "Member");
                ctx.getSource().sendSuccess(() -> Component.literal("Your OBLVION rank: " + rank), false);
                return 1;
            }));

            dispatcher.register(Commands.literal("obranklist").executes(ctx -> {
                ctx.getSource().sendSuccess(() -> Component.literal("Ranks: Owner, YouTuber, Content Creator, Admin, Moderator, VIP, Member"), false);
                return 1;
            }));

            dispatcher.register(Commands.literal("obnick")
                .then(Commands.literal("reset").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    NICKS.remove(player.getUUID());
                    player.setCustomName(null);
                    player.setCustomNameVisible(false);
                    ctx.getSource().sendSuccess(() -> Component.literal("Nickname reset. Note: this prototype changes overhead display name only."), false);
                    return 1;
                }))
                .then(Commands.argument("name", StringArgumentType.word()).executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    String nick = StringArgumentType.getString(ctx, "name");
                    if (nick.length() > 16) {
                        ctx.getSource().sendFailure(Component.literal("Nicknames must be 16 characters or fewer."));
                        return 0;
                    }
                    NICKS.put(player.getUUID(), nick);
                    player.setCustomName(Component.literal(nick));
                    player.setCustomNameVisible(true);
                    ctx.getSource().sendSuccess(() -> Component.literal("Nickname set to " + nick + " (overhead display only in this starter)."), false);
                    return 1;
                }))));

            dispatcher.register(Commands.literal("obrank")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("player", StringArgumentType.word())
                    .then(Commands.argument("rank", StringArgumentType.word()).executes(ctx -> {
                        String playerName = StringArgumentType.getString(ctx, "player");
                        String rankName = StringArgumentType.getString(ctx, "rank");
                        String normalized = findRank(rankName);
                        if (normalized == null) {
                            ctx.getSource().sendFailure(Component.literal("Unknown rank. Use: Owner, YouTuber, ContentCreator, Admin, Moderator, VIP, Member."));
                            return 0;
                        }
                        ServerPlayer target = ctx.getSource().getServer().getPlayerList().getPlayerByName(playerName);
                        if (target == null) {
                            ctx.getSource().sendFailure(Component.literal("Player must be online for this starter command."));
                            return 0;
                        }
                        RANKS.put(target.getUUID(), normalized);
                        ctx.getSource().sendSuccess(() -> Component.literal("Set " + target.getName().getString() + " rank to " + normalized + ". (Temporary until server restart in this prototype.)"), true);
                        target.sendSystemMessage(Component.literal("Your OBLVION rank is now " + normalized + "."));
                        return 1;
                    }))));
        });
    }

    private static String findRank(String input) {
        String key = input.replace(" ", "").toLowerCase();
        for (String rank : VALID_RANKS) if (rank.replace(" ", "").toLowerCase().equals(key)) return rank;
        return null;
    }
}
