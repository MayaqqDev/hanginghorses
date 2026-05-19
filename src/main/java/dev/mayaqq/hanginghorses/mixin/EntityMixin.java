package dev.mayaqq.hanginghorses.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Leashable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(
            method = "baseTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;level()Lnet/minecraft/world/level/Level;",
                    ordinal = 2
            )
    )
    private void tickClientLeash(CallbackInfo ci) {
        Entity ts = (Entity) (Object) this;
        if (ts instanceof Leashable leashable && leashable.getLeashHolder() != null && leashable.getLeashData() != null) {
            leashable.checkElasticInteractions(leashable.getLeashHolder(), leashable.getLeashData());
        }
    }
}
