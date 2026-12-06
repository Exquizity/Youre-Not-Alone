package com.yourenotalone.entity.broken.watching;

import com.yourenotalone.YoureNotAlone;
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
public class BrokenWatchingRenderer extends HumanoidMobRenderer<BrokenWatchingEntity, HumanoidModel<BrokenWatchingEntity>> {
    private static final ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, "textures/entity/broken/watching_broken.png");
    public BrokenWatchingRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(BrokenWatchingEntity entity) {
        return texture;
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BROKEN_WATCHING.get(),  BrokenWatchingRenderer::new);
    }
}
