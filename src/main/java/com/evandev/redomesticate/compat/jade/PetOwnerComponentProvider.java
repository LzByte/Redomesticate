package com.evandev.redomesticate.compat.jade;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum PetOwnerComponentProvider implements IEntityComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, EntityAccessor accessor, IPluginConfig config) {
        PetOwnerProvider.INSTANCE.decodeFromData(accessor).ifPresent(name -> tooltip.add(Component.translatable("jade.owner", name)));
    }

    @Override
    public ResourceLocation getUid() {
        return PetOwnerProvider.INSTANCE.getUid();
    }
}
