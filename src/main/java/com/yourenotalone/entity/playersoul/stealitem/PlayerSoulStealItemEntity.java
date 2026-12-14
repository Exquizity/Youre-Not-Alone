package com.yourenotalone.entity.playersoul.stealitem;

import com.jcraft.jorbis.Block;
import com.mojang.logging.LogUtils;
import com.yourenotalone.util.Scheduler;
import com.yourenotalone.world.events.EventContext;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PlayerSoulStealItemEntity extends Monster {
    private static final Logger LOGGER = LogUtils.getLogger();
    int phase = 0; // 1 = looking for chest and player | 2 = walking to chest
    int counter = 0; // used for counting ticks and stuff
    int attemptstosteal = 0; // how many times the entity has tried to steal
    BlockPos targetpos = null; // the target chest
    ServerPlayer targetplayer = null; // the target player
    ItemStack stolenitem = null; // the item that was taken
    Mob mob = this; // the mob

    public PlayerSoulStealItemEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        setSilent(true);
        setInvulnerable(true);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 100.0);
    }

    private static final EntityDataAccessor<Optional<UUID>> skin_owner =
            SynchedEntityData.defineId(PlayerSoulStealItemEntity.class, EntityDataSerializers.OPTIONAL_UUID);

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(skin_owner, Optional.empty());
    }

    public Optional<UUID> getSkinOwner() {
        return entityData.get(skin_owner);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        getSkinOwner().ifPresent(id -> tag.putUUID("SkinOwner", id));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID("SkinOwner")) {
            entityData.set(skin_owner, Optional.of(tag.getUUID("SkinOwner")));
        }
    }

    private void toggleChestOpenState(BlockPos pos, boolean open) {
        BlockState state = level().getBlockState(pos);
        if (!(state.getBlock() instanceof ChestBlock)) return; // chest was broken

        level().blockEvent(pos, state.getBlock(), 1, open ? 1 : 0);
        level().playSound(null, pos,
                open ? SoundEvents.CHEST_OPEN : SoundEvents.CHEST_CLOSE,
                SoundSource.BLOCKS, 0.5f, 1.0f);
    }

    private void stealFromChest(BlockPos pos) {
        attemptstosteal++;
        BlockState state = level().getBlockState(pos);
        if (!(state.getBlock() instanceof ChestBlock chestBlock)) return;

        Container chest = ChestBlock.getContainer(chestBlock, state, level(), pos, true);
        if (chest == null) return;

        int slot = random.nextInt(chest.getContainerSize());
        ItemStack stack = chest.getItem(slot);

        if (!stack.isEmpty()) {
            stolenitem = stack;
            chest.setItem(slot, ItemStack.EMPTY);
        } else { counter = - 20; }
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        counter++;

        if (targetplayer != null && !targetplayer.isAlive()) {
            discard();
            return;
        }

        if (phase == 0) {
            if (getSkinOwner().isEmpty()) { // keeps the same skin after a reload
                List<ServerPlayer> players = ((ServerLevel) level()).getServer().getPlayerList().getPlayers();
                if (!players.isEmpty()) {
                    ServerPlayer chosen = players.get(random.nextInt(players.size()));
                    entityData.set(skin_owner, Optional.of(chosen.getUUID()));
                }
            }
            phase = 1;

        }

        if (phase == 1) {
            Player nearestPlayer = level().getNearestPlayer(this, 50);
            if (nearestPlayer instanceof ServerPlayer) {
                targetplayer = (ServerPlayer) nearestPlayer; // the closest player to the entity will be the target player for this, if within 50 blocks
            }

            Optional<BlockPos> chest = BlockPos.findClosestMatch(mob.blockPosition(), 50, 50,
                    pos -> mob.level().getBlockEntity(pos) instanceof ChestBlockEntity);

            chest.ifPresent(pos -> targetpos = pos); // gets the nearest chests blockpos if it exists

            if (targetpos == null && targetplayer == null) {
                return;
            } else {phase = 2;} // phase 2 if targetpos and player are not null

        }

        if (phase == 2) {
            getNavigation().moveTo(targetpos.getX(), targetpos.getY(), targetpos.getZ(), 1.0);
            Optional<BlockPos> ischestclose = BlockPos.findClosestMatch(mob.blockPosition(), 3, 3,
                    pos -> mob.level().getBlockEntity(pos) instanceof ChestBlockEntity);

            if (ischestclose.isPresent()) {
                phase = 3;
                counter = 0;
                Scheduler.schedule(5, () -> {getNavigation().stop();});
            }
        }

        if (phase == 3) {
            getLookControl().setLookAt(Vec3.atCenterOf(targetpos));

            if (counter == 30) {
                toggleChestOpenState(targetpos, true);
                mob.swing(InteractionHand.MAIN_HAND);
                phase = 4;
                counter = 0;

            }
        }

        if (phase == 4) {
            getLookControl().setLookAt(Vec3.atCenterOf(targetpos));
            if (stolenitem == null && attemptstosteal != 10) {
                if (counter == 20) {
                    stealFromChest(targetpos);
                }
            } else {
                phase = 5;
                counter = 0;
                toggleChestOpenState(targetpos, false);
                LOGGER.info("found item");
            }
        }

        if (phase == 5) {
            if (!(stolenitem == null)) {
                setGuaranteedDrop(EquipmentSlot.MAINHAND); // drops it if killed
                if (counter == 5) {
                    setItemSlot(EquipmentSlot.MAINHAND, stolenitem);
                }

            }

            if (counter == 20) {
                phase = 6;
                counter = 0;
            }

        }

        if (phase == 6) {
            if (!(stolenitem == null)) {
                setTarget(targetplayer);
            }
        }
    }
}
