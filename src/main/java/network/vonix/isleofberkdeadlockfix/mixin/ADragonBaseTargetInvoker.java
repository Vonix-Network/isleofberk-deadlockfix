package network.vonix.isleofberkdeadlockfix.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Invokes the original {@code ADragonBase.m_6710_(LivingEntity)} setter. */
@Mixin(targets = "com.GACMD.isleofberk.entity.base.dragon.ADragonBase", remap = false)
public interface ADragonBaseTargetInvoker {
    @Invoker("m_6710_")
    void vonix$invokeSetTarget(LivingEntity target);
}
