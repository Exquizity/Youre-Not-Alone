package com.yourenotalone.entity.broken.real_chase;

import com.yourenotalone.entity.broken.BrokenEntity;
import com.yourenotalone.registry.ModSounds;
import com.yourenotalone.util.PlayerUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class BrokenRealChaseEntity extends BrokenEntity {
    int counter = 0;
    public BrokenRealChaseEntity(EntityType<? extends BrokenEntity> type, Level level) {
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
        if (level().isClientSide) {
            return;
        }

        PlayerUtil.runForEachPlayerInRangeOfBlockpos(this.level(), this.blockPosition(), 300, player -> {
            player.playNotifySound(ModSounds.BROKEN_CHASE.get(), SoundSource.PLAYERS, 1.0f, 0.85f);
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 25, 1, false, false));
        });
    }

    @Override
    public void onRemovedFromLevel() {
        super.onRemovedFromLevel();

        if (level().isClientSide) {
            Minecraft.getInstance().getSoundManager().stop(
                    ModSounds.BROKEN_CHASE.get().getLocation(), SoundSource.PLAYERS);
        }
    }

    @Override
    public void tick() {
        super.tick();
        counter++;
        if (level().isClientSide) {
            return;
        }

        if (tickCount > 440) {
            discard();
        }

        ServerPlayer target = PlayerUtil.getPlayerInRangeOfBlockpos(this.level(), this.blockPosition(), 300);
        if (target != null && counter == 4) {
            getNavigation().moveTo(target.getX(), target.getY(), target.getZ(), 0.655);
            counter = 0;
        }

        ServerPlayer inkillrangeplayer = PlayerUtil.getPlayerInRangeOfBlockpos(this.level(), this.blockPosition(), 2);
        if (inkillrangeplayer != null) {
            inkillrangeplayer.hurt(level().damageSources().mobAttack(this), 31.0f);
            inkillrangeplayer.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 25, 1, false, false));
            inkillrangeplayer.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 25, 1, false, false));

            if (inkillrangeplayer.isDeadOrDying()) {
                PlayerUtil.runForEachPlayerInRangeOfBlockpos(this.level(), this.blockPosition(), 100, player -> {
                    player.playNotifySound(ModSounds.BROKEN_KILL.get(), SoundSource.PLAYERS, 1.0f, 0.95f);
                });
                this.discard();
            }
        }

        RandomSource randomSource = getRandom();
        if (randomSource.nextInt(1, 35) == 1) {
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
    }


}
