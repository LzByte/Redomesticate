package com.evandev.redomesticate.fabric.mixin;

//? if fabric {
import com.evandev.redomesticate.event.EventProxy;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=26.1 {
/*import net.minecraft.world.level.portal.TeleportTransition;
*///?} else {
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

import java.util.Set;
//?}

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {

    //? if >=26.1 {
    /*@Inject(method = "teleport(Lnet/minecraft/world/level/portal/TeleportTransition;)Lnet/minecraft/server/level/ServerPlayer;", at = @At("HEAD"))
    private void redomesticate$onTeleport(TeleportTransition transition, CallbackInfoReturnable<ServerPlayer> cir) {
        EventProxy.onEntityTravelToDimension((ServerPlayer) (Object) this, transition.newLevel());
    }
    *///?} else {
    @Inject(method = "changeDimension", at = @At("HEAD"))
    private void redomesticate$onChangeDimension(DimensionTransition transition, CallbackInfoReturnable<Entity> cir) {
        EventProxy.onEntityTravelToDimension((ServerPlayer) (Object) this, transition.newLevel());
    }

    @Inject(method = "teleportTo(Lnet/minecraft/server/level/ServerLevel;DDDLjava/util/Set;FF)Z", at = @At("HEAD"))
    private void redomesticate$onPlayerTeleport(ServerLevel level, double x, double y, double z, Set<?> relativeMovements, float yRot, float xRot, CallbackInfoReturnable<Boolean> cir) {
        ServerPlayer player = (ServerPlayer) (Object) this;
        if (level == player.level()) {
            EventProxy.onEntityTeleport(player, player.position(), new Vec3(x, y, z));
        }
    }
    //?}
}
//?}
