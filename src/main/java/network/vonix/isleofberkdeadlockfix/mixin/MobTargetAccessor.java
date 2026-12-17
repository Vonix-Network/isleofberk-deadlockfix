package network.vonix.isleofberkdeadlockfix.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accesses {@code Mob.target} for the dragon target-event bypass guards. */
@Mixin(Mob.class)
public interface MobTargetAccessor {
    @Accessor("target")
    void vonix$setTarget(LivingEntity target);
}
