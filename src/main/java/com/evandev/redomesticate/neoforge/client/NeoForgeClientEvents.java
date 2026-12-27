package com.evandev.redomesticate.neoforge.client;

//? if neoforge {
/*import com.evandev.redomesticate.client.LayerManager;
import com.evandev.redomesticate.Constants;
import com.evandev.redomesticate.client.event.OutlineColorCallback;
import com.evandev.redomesticate.client.particle.*;
import com.evandev.redomesticate.client.registry.OreColorRegistry;
import com.evandev.redomesticate.client.render.*;
import com.evandev.redomesticate.content.entity.HighlightedBlockEntity;
import com.evandev.redomesticate.content.item.DeedOfOwnershipItem;
import com.evandev.redomesticate.content.item.FeatherOnAStickItem;
import com.evandev.redomesticate.registry.ModEntities;
import com.evandev.redomesticate.registry.ModItems;
import com.evandev.redomesticate.registry.ModParticles;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.entity.EntityRenderer;
//? if <26.1 {
import net.minecraft.client.renderer.item.ItemProperties;
//?}
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
//? if >=26.4 {
/^import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.registries.RegisterEvent;
^///?} else {
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
//?}

import java.util.List;
import java.util.stream.Collectors;

public class NeoForgeClientEvents {

    @EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {

        //? if >=26.4 {
        /^@SubscribeEvent
        public static void registerRenderers(RegisterEvent event) {
            if (!event.getRegistryKey().equals(ClientRegistries.ENTITY_RENDERER)) return;

            registerRenderer(event, ModEntities.CHAIN_LIGHTNING.get(), ChainLightningRender::new);
            registerRenderer(event, ModEntities.GIANT_BUBBLE.get(), GiantBubbleRender::new);
            registerRenderer(event, ModEntities.PSYCHIC_WALL.get(), PsychicWallRender::new);
            registerRenderer(event, ModEntities.HIGHLIGHTED_BLOCK.get(), HighlightedBlockRender::new);
            registerRenderer(event, ModEntities.FOLLOWING_JUKEBOX.get(), JukeboxFollowerRender::new);
            registerRenderer(event, ModEntities.RECALL_BALL.get(), RecallBallRender::new);
            registerRenderer(event, ModEntities.FEATHER.get(), FeatherRender::new);
        }

        @SubscribeEvent
        public static void setupParticles(RegisterEvent event) {
            if (!event.getRegistryKey().equals(ClientRegistries.PARTICLE_PROVIDER)) return;

            registerParticle(event, ModParticles.DEFLECTION_SHIELD.get(), sprites -> new ParticleDeflectionShield.Factory());
            registerParticle(event, ModParticles.MAGNET.get(), ParticleMagnet.Factory::new);
            registerParticle(event, ModParticles.ZZZ.get(), ParticleZZZ.Factory::new);
            registerParticle(event, ModParticles.GIANT_POP.get(), ParticleGiantPop.Factory::new);
            registerParticle(event, ModParticles.SIMPLE_BUBBLE.get(), ParticleSimpleBubble.Factory::new);
            registerParticle(event, ModParticles.VAMPIRE.get(), ParticleVampire.Factory::new);
            registerParticle(event, ModParticles.SNIFF.get(), ParticleSniff.Factory::new);
            registerParticle(event, ModParticles.PSYCHIC_WALL.get(), ParticlePsychicWall.Factory::new);
            registerParticle(event, ModParticles.INTIMIDATION.get(), sprites -> new ParticleIntimidation.Factory());
            registerParticle(event, ModParticles.BLIGHT.get(), ParticleBlight.Factory::new);
            registerParticle(event, ModParticles.QUESTION_MARK_PARTICLE_TYPE.get(), ParticleQuestionMark.Factory::new);
        }

        private static <T extends Entity> void registerRenderer(RegisterEvent event, EntityType<T> type, EntityRendererProvider<T> provider) {
            event.register(ClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), () -> provider);
        }

        private static <T extends ParticleOptions> void registerParticle(RegisterEvent event, ParticleType<T> type, ParticleResources.SpriteParticleRegistration<T> registration) {
            event.register(ClientRegistries.PARTICLE_PROVIDER, BuiltInRegistries.PARTICLE_TYPE.getKey(type), () -> ParticleResources.instantiateSpriteParticleRegistration(type, registration));
        }

        ^///?} else {
        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(ModEntities.CHAIN_LIGHTNING.get(), ChainLightningRender::new);
            event.registerEntityRenderer(ModEntities.GIANT_BUBBLE.get(), GiantBubbleRender::new);
            event.registerEntityRenderer(ModEntities.PSYCHIC_WALL.get(), PsychicWallRender::new);
            event.registerEntityRenderer(ModEntities.HIGHLIGHTED_BLOCK.get(), HighlightedBlockRender::new);
            event.registerEntityRenderer(ModEntities.FOLLOWING_JUKEBOX.get(), JukeboxFollowerRender::new);
            event.registerEntityRenderer(ModEntities.RECALL_BALL.get(), RecallBallRender::new);
            event.registerEntityRenderer(ModEntities.FEATHER.get(), FeatherRender::new);
        }

        @SubscribeEvent
        public static void setupParticles(RegisterParticleProvidersEvent event) {
            event.registerSpecial(ModParticles.DEFLECTION_SHIELD.get(), new ParticleDeflectionShield.Factory());
            event.registerSpriteSet(ModParticles.MAGNET.get(), ParticleMagnet.Factory::new);
            event.registerSpriteSet(ModParticles.ZZZ.get(), ParticleZZZ.Factory::new);
            event.registerSpriteSet(ModParticles.GIANT_POP.get(), ParticleGiantPop.Factory::new);
            event.registerSpriteSet(ModParticles.SIMPLE_BUBBLE.get(), ParticleSimpleBubble.Factory::new);
            event.registerSpriteSet(ModParticles.VAMPIRE.get(), ParticleVampire.Factory::new);
            event.registerSpriteSet(ModParticles.SNIFF.get(), ParticleSniff.Factory::new);
            event.registerSpriteSet(ModParticles.PSYCHIC_WALL.get(), ParticlePsychicWall.Factory::new);
            event.registerSpecial(ModParticles.INTIMIDATION.get(), new ParticleIntimidation.Factory());
            event.registerSpriteSet(ModParticles.BLIGHT.get(), ParticleBlight.Factory::new);
            event.registerSpriteSet(ModParticles.QUESTION_MARK_PARTICLE_TYPE.get(), ParticleQuestionMark.Factory::new);
        }
        //?}

        @SubscribeEvent
        @OnlyIn(Dist.CLIENT)
        @SuppressWarnings({"unchecked"})
        public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
            List<EntityType<? extends LivingEntity>> entityTypes = ImmutableList.copyOf(
                    BuiltInRegistries.ENTITY_TYPE.stream()
                            .filter(LayerManager::canApply)
                            .filter(DefaultAttributes::hasSupplier)
                            .map(entityType -> (EntityType<? extends LivingEntity>) entityType)
                            .collect(Collectors.toList()));

            entityTypes.forEach((entityType -> {
                //? if >=26.1 {
                /^EntityRenderer<?, ?> renderer = event.getRenderer(entityType);
                ^///?} else {
                EntityRenderer<?> renderer = event.getRenderer(entityType);
                //?}
                if (renderer != null) {
                    LayerManager.addLayerIfApplicable(entityType, renderer);
                }
            }));
        }

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                OutlineColorCallback.LISTENERS.add(entity -> {
                    if (entity instanceof HighlightedBlockEntity blockEntity) {
                        return OreColorRegistry.getBlockColor(blockEntity.getBlockState());
                    }
                    return null;
                });

                //? if <26.1 {
                ItemProperties.register(ModItems.FEATHER_ON_A_STICK.get(), ResourceLocation.withDefaultNamespace("cast"), (stack, level, entity, seed) -> {
                    if (entity == null) {
                        return 0.0F;
                    } else {
                        boolean isMainHand = entity.getMainHandItem() == stack;
                        boolean isOffHand = entity.getOffhandItem() == stack;

                        if (entity.getMainHandItem().getItem() instanceof FeatherOnAStickItem) {
                            isOffHand = false;
                        }

                        return (isMainHand || isOffHand) && entity instanceof Player player && player.fishing != null ? 1.0F : 0.0F;
                    }
                });

                ItemProperties.register(ModItems.DEED_OF_OWNERSHIP.get(),
                        ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, "bound"),
                        (stack, level, entity, seed) -> DeedOfOwnershipItem.isBound(stack) ? 1.0F : 0.0F
                );
                //?}
            });
        }
    }
}
*///?}
