package network.vonix.isleofberkdeadlockfix.mixin;

import com.GACMD.isleofberk.entity.base.dragon.ADragonBase;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.ForgeHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Guards the Isle of Berk dragon living-update event crash path.
 *
 * <p>Forge's {@code ForgeHooks.onLivingUpdate} runs {@code LivingEvent.LivingUpdateEvent} for
 * every living entity. For {@code ADragonBase} entities that event path is where the affected
 * pack throws and then dies in the Log4j {@code MessageSupplier} loader-constraint failure.
 * Returning {@code false} at HEAD skips only the event post for Isle of Berk dragons; vanilla
 * and other mods' living-update events are unchanged.</p>
 */
@Mixin(value = ForgeHooks.class, remap = false)
public abstract class ForgeHooksMixin {
    @Inject(method = "onLivingUpdate", at = @At("HEAD"), cancellable = true, remap = false)
    private static void vonix$skipDragonLivingUpdateEvent(
            LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof ADragonBase) {
            cir.setReturnValue(false);
        }
    }
}
