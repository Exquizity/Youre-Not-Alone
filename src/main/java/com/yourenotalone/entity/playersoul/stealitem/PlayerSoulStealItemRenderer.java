package com.yourenotalone.entity.playersoul.stealitem;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.entity.playersoul.stealitem.PlayerSoulStealItemEntity;
import com.yourenotalone.registry.ModEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import java.util.UUID;

@EventBusSubscriber(modid = YoureNotAlone.MODID, value = Dist.CLIENT)
public class PlayerSoulStealItemRenderer extends HumanoidMobRenderer<PlayerSoulStealItemEntity, PlayerModel<PlayerSoulStealItemEntity>> {
    private final PlayerModel<PlayerSoulStealItemEntity> wideModel;
    private final PlayerModel<PlayerSoulStealItemEntity> slimModel;

    public PlayerSoulStealItemRenderer(EntityRendererProvider.Context context) {
        super(context, new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER), false), 0.5f);
        wideModel = model;
        slimModel = new PlayerModel<>(context.bakeLayer(ModelLayers.PLAYER_SLIM), true);
    }

    private PlayerSkin getSkin(PlayerSoulStealItemEntity entity) {
        UUID id = entity.getSkinOwner().orElse(entity.getUUID());
        ClientPacketListener connection = Minecraft.getInstance().getConnection();
        PlayerInfo info = connection == null ? null : connection.getPlayerInfo(id);
        return info != null ? info.getSkin() : DefaultPlayerSkin.get(id);
    }

    @Override
    public void render(PlayerSoulStealItemEntity entity, float yaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int light) {
        model = getSkin(entity).model() == PlayerSkin.Model.SLIM ? slimModel : wideModel;
        super.render(entity, yaw, partialTicks, poseStack, buffer, light);
    }

    @Override
    public ResourceLocation getTextureLocation(PlayerSoulStealItemEntity entity) {
        return getSkin(entity).texture();
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.PLAYERSOUL_STEALITEM.get(), PlayerSoulStealItemRenderer::new);
    }
}