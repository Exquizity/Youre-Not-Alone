package com.yourenotalone.entity.unidentified;

import com.yourenotalone.YoureNotAlone;
import com.yourenotalone.registry.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@EventBusSubscriber(modid = YoureNotAlone.MODID, value = Dist.CLIENT)
public class UnidentifiedRenderer extends GeoEntityRenderer<UnidentifiedEntity> {

    public UnidentifiedRenderer(EntityRendererProvider.Context context) {
        super(context, new UnidentifiedModel());
        this.shadowRadius = 1.25f;
        withScale(2.5f);
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.UNIDENTIFIED.get(), UnidentifiedRenderer::new);
    }
}
