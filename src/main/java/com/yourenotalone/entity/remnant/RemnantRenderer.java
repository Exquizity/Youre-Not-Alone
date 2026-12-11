package com.yourenotalone.entity.remnant;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.registry.ModEntities;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@EventBusSubscriber(modid = YoureNotAlone.MODID, value = Dist.CLIENT)
public class RemnantRenderer extends GeoEntityRenderer<RemnantEntity> {

    public RemnantRenderer(EntityRendererProvider.Context context) {
        super(context, new RemnantModel());
        this.shadowRadius = 0.5f;
    }

    @Override
    public RenderType getRenderType(RemnantEntity animatable, ResourceLocation texture,
                                    MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityTranslucent(texture);
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.REMNANT.get(), RemnantRenderer::new);
    }
}
