package com.evandev.redomesticate.mixin;

import com.evandev.redomesticate.Constants;
import com.evandev.redomesticate.config.ModConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.stream.Stream;

@Mixin(EnchantmentMenu.class)
public class EnchantmentMenuMixin {

    @WrapOperation(method = "getEnchantmentList", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;selectEnchantment(Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/item/ItemStack;ILjava/util/stream/Stream;)Ljava/util/List;"))
    private List<EnchantmentInstance> redomesticate$excludeLootOnlyCurses(RandomSource random, ItemStack stack, int cost, Stream<Holder<Enchantment>> possibleEnchantments, Operation<List<EnchantmentInstance>> original) {
        if (ModConfig.get().petCurseEnchantmentsLootOnly) {
            possibleEnchantments = possibleEnchantments.filter(enchantment -> !redomesticate$isPetCurse(enchantment));
        }
        return original.call(random, stack, cost, possibleEnchantments);
    }

    @Unique
    private static boolean redomesticate$isPetCurse(Holder<Enchantment> enchantment) {
        return enchantment.is(EnchantmentTags.CURSE) && enchantment.unwrapKey().map(key -> key.location().getNamespace().equals(Constants.MOD_ID)).orElse(false);
    }
}
