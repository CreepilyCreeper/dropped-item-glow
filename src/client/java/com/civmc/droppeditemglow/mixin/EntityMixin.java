package com.civmc.droppeditemglow.mixin;

import com.civmc.droppeditemglow.DroppedItemGlowConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    
    @Shadow public abstract Vec3d getPos();
    
    /**
     * Makes dropped items appear as glowing when the mod is enabled.
     * This hooks into the vanilla glowing system used by spectral arrows and the Glowing effect.
     * When renderThroughBlocks is disabled, only items with line-of-sight to the camera glow.
     */
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void droppeditemglow$makeItemsGlow(CallbackInfoReturnable<Boolean> cir) {
        Entity self = (Entity) (Object) this;
        if (self instanceof ItemEntity && DroppedItemGlowConfig.get().enabled) {
            DroppedItemGlowConfig config = DroppedItemGlowConfig.get();
            
            if (!config.renderThroughBlocks) {
                // Check if item is visible (not blocked by terrain)
                MinecraftClient mc = MinecraftClient.getInstance();
                if (mc.player != null && mc.world != null) {
                    Vec3d cameraPos = mc.gameRenderer.getCamera().getPos();
                    Vec3d itemPos = self.getPos().add(0, 0.25, 0); // Offset slightly for better center
                    
                    BlockHitResult result = mc.world.raycast(new RaycastContext(
                            cameraPos,
                            itemPos,
                            RaycastContext.ShapeType.VISUAL,
                            RaycastContext.FluidHandling.NONE,
                            self
                    ));
                    
                    // If we hit a block before reaching the item, don't glow
                    if (result.getType() == HitResult.Type.BLOCK) {
                        double distToItem = cameraPos.squaredDistanceTo(itemPos);
                        double distToBlock = cameraPos.squaredDistanceTo(result.getPos());
                        if (distToBlock < distToItem - 0.1) {
                            return; // Don't modify - let vanilla handle it (no glow)
                        }
                    }
                }
            }
            
            cir.setReturnValue(true);
        }
    }
    
    /**
     * Returns white (0xFFFFFF) as the team color for item entities to create a white outline.
     * This overrides the default team color when our glow effect is active.
     */
    @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
    private void droppeditemglow$setWhiteGlowColor(CallbackInfoReturnable<Integer> cir) {
        if ((Object) this instanceof ItemEntity && DroppedItemGlowConfig.get().enabled) {
            // Return white color (RGB: 255, 255, 255)
            cir.setReturnValue(0xFFFFFF);
        }
    }
}


