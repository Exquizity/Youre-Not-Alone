package com.yourenotalone.entity.unidentified;

import com.yourenotalone.YoureNotAlone;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class UnidentifiedModel extends GeoModel<UnidentifiedEntity> {

    private static final ResourceLocation MODEL = path("geo/entity/unidentified.geo.json");
    private static final ResourceLocation ANIMATIONS = path("animations/entity/unidentified.animation.json");
    private static final ResourceLocation TEXTURE = path("textures/entity/unidentified.png");

    private static ResourceLocation path(String path) {
        return ResourceLocation.fromNamespaceAndPath(YoureNotAlone.MODID, path);
    }

    @Override
    public ResourceLocation getModelResource(UnidentifiedEntity entity) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(UnidentifiedEntity entity) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(UnidentifiedEntity entity) {
        return ANIMATIONS;
    }
}
