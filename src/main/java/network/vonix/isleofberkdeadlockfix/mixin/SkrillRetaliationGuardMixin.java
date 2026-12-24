package network.vonix.isleofberkdeadlockfix.mixin;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import network.vonix.isleofberkdeadlockfix.state.SkrillRetaliationState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Isle of Berk 1.2.0 Skrill.m_6469_ (hurt) retaliates against a melee LivingEntity attacker by
 * setting it on fire and calling attacker.hurt(mobAttack(this), 4.0). If the attacker is another
 * Skrill, the two hurt overrides retaliate back and forth until StackOverflowError.
 *
 * <p>Redirect only that outgoing retaliation call inside Skrill.m_6469_ with a per-thread
 * re-entry guard: the first retaliation resolves normally and a nested retaliation is skipped.
 * Other Skrill behavior and the rest of Isle of Berk are untouched.</p>
 */
@Mixin(targets = "com.GACMD.isleofberk.entity.dragons.skrill.Skrill", remap = false)
public abstract class SkrillRetaliationGuardMixin {
    @Redirect(
            method = "m_6469_(Lnet/minecraft/world/damagesource/DamageSource;F)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;m_6469_(Lnet/minecraft/world/damagesource/DamageSource;F)Z",
                    remap = false
            ),
            remap = false,
            require = 1
    )
    private boolean isleofberkdeadlockfix$guardRetaliation(
            LivingEntity attacker, DamageSource source, float amount) {
        if (!SkrillRetaliationState.enter()) {
            return false;
        }
        try {
            return attacker.hurt(source, amount);
        } finally {
            SkrillRetaliationState.exit();
        }
    }
}
