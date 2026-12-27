package com.evandev.redomesticate.data.trades;

//? if <26.1 {
import com.evandev.redomesticate.config.ModConfig;
import com.evandev.redomesticate.util.VersionCompat;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SellingEnchantedBook implements VillagerTrades.ItemListing {
    private final ResourceKey<Enchantment> enchantment;
    private final int maxLevel;
    private final int emeraldCount;
    private final int maxUses;
    private final int villagerXp;
    private final float priceMultiplier;

    public SellingEnchantedBook(ResourceKey<Enchantment> enchantment, int maxLevel, int emeraldCount, int maxUses, int villagerXp, float priceMultiplier) {
        this.enchantment = enchantment;
        this.maxLevel = maxLevel;
        this.emeraldCount = emeraldCount;
        this.maxUses = maxUses;
        this.villagerXp = villagerXp;
        this.priceMultiplier = priceMultiplier;
    }

    @Override
    public @Nullable MerchantOffer getOffer(@NotNull Entity trader, @NotNull RandomSource random) {
        if (!ModConfig.get().isEnchantmentEnabled(this.enchantment)) return null;

        return trader.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolder(this.enchantment).map(holder -> {
            ItemStack book = VersionCompat.createEnchantedBook(new EnchantmentInstance(holder, Mth.nextInt(random, 1, this.maxLevel)));
            return new MerchantOffer(new ItemCost(Items.EMERALD, this.emeraldCount), book, this.maxUses, this.villagerXp, this.priceMultiplier);
        }).orElse(null);
    }
}
//?}
