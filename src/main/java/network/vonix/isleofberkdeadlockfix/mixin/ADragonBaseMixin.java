package network.vonix.isleofberkdeadlockfix.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Guards the Isle of Berk {@code ADragonBase.setTarget} path.
 *
 * <p>{@code ADragonBase.m_6710_(LivingEntity)} calls the vanilla
 * {@code TamableAnimal.m_6710_} setter, which posts Forge's
 * {@code LivingSetAttackTargetEvent}. In the affected pack a listener exception on that event is
 * amplified by a Log4j loader-constraint failure and kills the server. Redirect the super setter
 * to write the inherited {@code Mob.target} field directly through {@link MobTargetAccessor} so
 * the dragon's target state still changes without re-entering the broken event path.</p>
 *
 * <p>The C2ME/worldgen {@code ADragonBase.isWaterBelow()} guard moved to the separate
 * {@code isleofberkc2mecompat} companion in 1.2.5.</p>
 */
@Pseudo
@Mixin(targets = "com.GACMD.isleofberk.entity.base.dragon.ADragonBase", remap = false)
public abstract class ADragonBaseMixin {
    @Redirect(
            method = "m_6710_",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/TamableAnimal;m_6710_(Lnet/minecraft/world/entity/LivingEntity;)V"
            )
    )
    private void vonix$setTargetWithoutEvent(TamableAnimal dragon, LivingEntity target) {
        ((MobTargetAccessor) dragon).vonix$setTarget(target);
    }
}
