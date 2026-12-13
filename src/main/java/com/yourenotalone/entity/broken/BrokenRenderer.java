package com.yourenotalone.entity.broken;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.entity.broken.chasing.BrokenChasingEntity;
import com.yourenotalone.entity.broken.real_chase.BrokenRealChaseEntity;
import com.yourenotalone.entity.broken.story_stare.BrokenStoryStareEntity;
import com.yourenotalone.entity.broken.watching.BrokenWatchingEntity;
import com.yourenotalone.registry.ModEntities;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = YoureNotAlone.MODID, value = Dist.CLIENT)
public class BrokenRenderer<T extends BrokenEntity> extends HumanoidMobRenderer<T, HumanoidModel<T>> {

    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            YoureNotAlone.MODID, "textures/entity/broken/watching_broken.png");

    public BrokenRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return TEXTURE;
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BROKEN_WATCHING.get(),
                ctx -> new BrokenRenderer<BrokenWatchingEntity>(ctx));
        event.registerEntityRenderer(ModEntities.BROKEN_CHASING.get(),
                ctx -> new BrokenRenderer<BrokenChasingEntity>(ctx));
        event.registerEntityRenderer(ModEntities.BROKEN_REAL_CHASE.get(),
                ctx -> new BrokenRenderer<BrokenRealChaseEntity>(ctx));
        event.registerEntityRenderer(ModEntities.BROKEN_STORY_STARE.get(),
                ctx -> new BrokenRenderer<BrokenStoryStareEntity>(ctx));
    }
}
