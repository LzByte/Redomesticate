package com.evandev.redomesticate.mixin;

import com.evandev.redomesticate.config.ModConfig;
import com.evandev.redomesticate.registry.ModVillagers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.npc.VillagerProfession;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;
//? if >=26.1 {
/*import net.minecraft.world.entity.monster.zombie.ZombieVillager;
*///?} else {
import net.minecraft.world.entity.monster.ZombieVillager;
//?}

@Mixin(ZombieVillager.class)
public class ZombieVillagerMixin {

    //? if >=26.3 {
    /*@WrapOperation(method = "initializeZombieVillagerData", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/DefaultedRegistry;getRandom(Lnet/minecraft/util/RandomSource;)Ljava/util/Optional;"))
    private static Optional<Holder.Reference<VillagerProfession>> redomesticate$excludeAnimalTamer(DefaultedRegistry<VillagerProfession> registry, RandomSource random, Operation<Optional<Holder.Reference<VillagerProfession>>> original) {
    *///?} elif >=26.1 {
    /*@WrapOperation(method = "initializeVillagerData", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/DefaultedRegistry;getRandom(Lnet/minecraft/util/RandomSource;)Ljava/util/Optional;"))
    private Optional<Holder.Reference<VillagerProfession>> redomesticate$excludeAnimalTamer(DefaultedRegistry<VillagerProfession> registry, RandomSource random, Operation<Optional<Holder.Reference<VillagerProfession>>> original) {
    *///?} else {
    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/DefaultedRegistry;getRandom(Lnet/minecraft/util/RandomSource;)Ljava/util/Optional;"))
    private Optional<Holder.Reference<VillagerProfession>> redomesticate$excludeAnimalTamer(DefaultedRegistry<VillagerProfession> registry, RandomSource random, Operation<Optional<Holder.Reference<VillagerProfession>>> original) {
    //?}
        Optional<Holder.Reference<VillagerProfession>> profession = original.call(registry, random);
        return ModConfig.get().animalTamerVillager ? profession : profession.filter(holder -> holder.value() != ModVillagers.ANIMAL_TAMER.get());
    }
}
