package com.yourenotalone.entity.broken.story_stare;

import com.yourenotalone.entity.broken.BrokenEntity;
import com.yourenotalone.entity.broken.real_chase.BrokenRealChaseEntity;
import com.yourenotalone.registry.ModEntities;
import com.yourenotalone.registry.ModSounds;
import com.yourenotalone.util.PlayerUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class BrokenStoryStareEntity extends BrokenEntity {
    public BrokenStoryStareEntity(EntityType<? extends BrokenEntity> type, Level level) {
        super(type, level);
    }

    private void sendmessage(String string) {
        PlayerUtil.runForEachPlayerInServer(this.getServer(), player -> {
            player.sendSystemMessage(Component.literal("<Broken> " + string).withStyle(ChatFormatting.RED));
        });
    }

    @Override
    public void onAddedToLevel() {
        super.onAddedToLevel();

        MinecraftServer server = getServer();
        if (server == null) {
            return;
        }

        PlayerUtil.runForEachPlayerInServer(server, player -> {
            player.lookAt(EntityAnchorArgument.Anchor.EYES, this, EntityAnchorArgument.Anchor.EYES);
            player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 25, 1, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 25, 1, false, false));
            player.playNotifySound(ModSounds.BROKEN_ENRAGING.get(), SoundSource.PLAYERS, 1.0f, 0.85f);
            level().playSound(null, blockPosition(), SoundEvents.AMBIENT_CAVE.value(), SoundSource.AMBIENT, 1.0f, 1.0f);
        });


    }

    @Override
    public void tick() {
        super.tick();
        RandomSource randomSource = getRandom();
        if (level().isClientSide) {
            return;
        }

        if (randomSource.nextInt(1, 15) == 1) {
            int num = randomSource.nextInt(1, 10);

            if (num == 0) {
                sendmessage("WHY ARE YOU HERE");
            } else if (num == 1) {
                sendmessage("YOU KNOW YOU ARE NOT MEANT TO BE HERE");
            } else if (num == 2) {
                sendmessage("LEAVE");
            } else if (num == 3) {
                sendmessage("LEAVE NOW");
            } else if (num == 4) {
                sendmessage("ALL OF THIS IS YOUR FAULT");
            } else if (num == 5) {
                sendmessage("I HATE YOU");
            } else if (num == 6) {
                sendmessage("LOOK WHAT YOU DID TO ME");
            } else if (num == 7) {
                sendmessage("DO YOU LIKE WHAT YOU HAVE DONE TO ME?");
            } else if (num == 8) {
                sendmessage("DIE");
            } else {
                sendmessage("ROT IN HELL");
            }
        }

        if (tickCount == 185) {
            BrokenRealChaseEntity brokenRealChaseEntity = ModEntities.BROKEN_REAL_CHASE.get().create(this.level());
            if (brokenRealChaseEntity == null) {
                return;
            }

            brokenRealChaseEntity.moveTo(this.getBlockX(), this.getBlockY(), this.getBlockZ(), 0.0F, 0.0F);
            this.level().addFreshEntity(brokenRealChaseEntity);
            this.discard();
        }
    }
}