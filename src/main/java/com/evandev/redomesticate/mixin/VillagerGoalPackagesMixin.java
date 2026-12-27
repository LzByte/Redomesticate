package com.evandev.redomesticate.mixin;

import com.evandev.redomesticate.config.ModConfig;
import com.evandev.redomesticate.registry.ModPOIs;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.behavior.VillagerGoalPackages;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;

@Mixin(VillagerGoalPackages.class)
public class VillagerGoalPackagesMixin {

    //? if >=26.1 {
    /*@WrapOperation(method = "getCorePackage", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/npc/villager/VillagerProfession;acquirableJobSite()Ljava/util/function/Predicate;"))
    *///?} else {
    @WrapOperation(method = "getCorePackage", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/npc/VillagerProfession;acquirableJobSite()Ljava/util/function/Predicate;"))
    //?}
    private static Predicate<Holder<PoiType>> redomesticate$ignorePetBeds(VillagerProfession profession, Operation<Predicate<Holder<PoiType>>> original) {
        return original.call(profession).and(poiType -> ModConfig.get().animalTamerVillager || !poiType.is(ModPOIs.PET_BED_KEY));
    }
}
