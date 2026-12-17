package network.vonix.isleofberkdeadlockfix.mixin;

import com.GACMD.isleofberk.entity.base.dragon.ADragonBase;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Guards the Isle of Berk dragon-feed taming goal target clear/assign path.
 *
 * <p>{@code T2DragonFeedTamingGoal.m_8037_} calls {@code ADragonBase.m_6710_(LivingEntity)},
 * which posts Forge's target event and can trigger the same fatal listener/LinkageError path.
 * Null clears are written directly to {@code Mob.target}; non-null targets still go through the
 * original {@code ADragonBase} setter via {@link ADragonBaseTargetInvoker}, which is itself
 * covered by {@code ADragonBaseMixin}'s redirect.</p>
 */
@Pseudo
@Mixin(targets = "com.GACMD.isleofberk.entity.AI.taming.T2DragonFeedTamingGoal", remap = false)
public abstract class DragonFeedTamingGoalMixin {
    @Redirect(
            method = "m_8037_",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/GACMD/isleofberk/entity/base/dragon/ADragonBase;m_6710_(Lnet/minecraft/world/entity/LivingEntity;)V",
                    remap = false
            ),
            remap = false
    )
    private void vonix$clearTargetWithoutEvent(ADragonBase dragon, LivingEntity target) {
        if (target == null) {
            ((MobTargetAccessor) dragon).vonix$setTarget(null);
        } else {
            ((ADragonBaseTargetInvoker) dragon).vonix$invokeSetTarget(target);
        }
    }
}
