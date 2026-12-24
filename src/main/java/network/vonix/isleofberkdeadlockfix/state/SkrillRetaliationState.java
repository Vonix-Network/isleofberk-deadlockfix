package network.vonix.isleofberkdeadlockfix.state;

/**
 * Per-thread depth flag for the Skrill melee retaliation redirect.
 *
 * <p>Lives outside the {@code *.mixin} package on purpose: Mixin's class loader refuses direct
 * references to non-mixin classes inside a defined mixin package
 * ({@code IllegalClassLoadError: ... is in a defined mixin package ... and cannot be referenced
 * directly}), which crashed the server the first time the Skrill retaliation path ran.</p>
 *
 * <p>The first Skrill retaliation resolves normally; a retaliation triggered from inside that
 * call is skipped so two Skrills cannot recursively hurt each other forever.</p>
 */
public final class SkrillRetaliationState {
    private static final ThreadLocal<Boolean> RETALIATING = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private SkrillRetaliationState() {
    }

    public static boolean enter() {
        if (Boolean.TRUE.equals(RETALIATING.get())) {
            return false;
        }
        RETALIATING.set(Boolean.TRUE);
        return true;
    }

    public static void exit() {
        RETALIATING.set(Boolean.FALSE);
    }
}
