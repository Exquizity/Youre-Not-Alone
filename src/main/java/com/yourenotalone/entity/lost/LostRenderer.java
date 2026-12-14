package com.yourenotalone.entity.lost;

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
public final class LostRenderer extends HumanoidMobRenderer<LostEntity, HumanoidModel<LostEntity>> {

    private static final ResourceLocation[] FRAMES = {
            ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, "textures/entity/lost/static_frame_0.png"),
            ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, "textures/entity/lost/static_frame_1.png"),
            ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, "textures/entity/lost/static_frame_2.png"),
            ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, "textures/entity/lost/static_frame_3.png")
    };

    public LostRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(LostEntity entity) {
        return FRAMES[(entity.tickCount / 2) % FRAMES.length];
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.LOST.get(), LostRenderer::new);
    }
}
