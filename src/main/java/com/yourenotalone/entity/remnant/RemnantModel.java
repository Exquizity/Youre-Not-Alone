package com.yourenotalone.entity.remnant;

import com.yourenotalone.YoureNotAlone;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class RemnantModel extends GeoModel<RemnantEntity> {

    private static final ResourceLocation MODEL = path("geo/entity/remnant.geo.json");
    private static final ResourceLocation ANIMATIONS = path("animations/entity/remnant.animation.json");
    private static final ResourceLocation TEXTURE = path("textures/entity/remnant.png");

    private static ResourceLocation path(String path) {
        return ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, path);
    }

    @Override
    public ResourceLocation getModelResource(RemnantEntity entity) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(RemnantEntity entity) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(RemnantEntity entity) {
        return ANIMATIONS;
    }
}
