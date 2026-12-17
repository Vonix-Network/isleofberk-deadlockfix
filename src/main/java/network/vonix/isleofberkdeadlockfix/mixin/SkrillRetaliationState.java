package network.vonix.isleofberkdeadlockfix.mixin;

/**
 * Per-thread depth flag for the Skrill melee retaliation redirect.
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
