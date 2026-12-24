# IOB Deadlock Fixes

A Forge 1.18.2 compatibility companion for the discontinued **Isle of Berk 1.2.0** mod by the
GACMD team. The published jar guards the Isle of Berk server crash paths and keeps the optional
IoB Variant Loader soft dependency.

This project does not bundle or redistribute Isle of Berk, Variant Loader, GeckoLib, or C2ME.

## What it fixes

1. **Dragon target-event crash path** — `ADragonBase.m_6710_` (`setTarget`) bypasses the broken
   Forge `LivingSetAttackTargetEvent` path through a direct `Mob.target` write.
   `T2DragonFeedTamingGoal` uses the same bypass for null clears and routes non-null targets
   through the original setter.
2. **Dragon living-update event crash path** — `ForgeHooks.onLivingUpdate` is skipped only for
   `ADragonBase` entities, avoiding the listener/LinkageError path while leaving other living
   entities unchanged.
3. **Skrill melee retaliation recursion** — `Skrill.m_6469_` (`hurt`) retaliates against a melee
   LivingEntity attacker by calling `attacker.hurt(...)`. Two Skrills retaliating against each
   other recurse until `StackOverflowError`. The outgoing retaliation call is redirect-guarded with
   a per-thread one-retaliation state; the first hit still resolves normally.
4. **Optional IoB Variant Loader ownerless follow goal** — `AltFollowGoal` rejects ownerless
   activation (`m_8036_`/`canUse`) and stops navigation while cancelling an ownerless tick
   (`m_8037_`/`tick`), preventing null-owner `LookControl`/navigation crashes. The adapter is a
   soft `@Pseudo` mixin config and is inactive when Variant Loader is absent.

## C2ME moved to its own companion

The **C2ME world-generation chunk deadlock guard** (`ADragonBase.isWaterBelow` off-server-thread
guard) was moved out of this mod in **1.2.5** into the dedicated
[IOB C2ME Compat](https://github.com/Vonix-Network/isleofberk-c2me-compat) companion
(`isleofberk-c2me-compat-1.0.0.jar`, modId `isleofberkc2mecompat`). Install both companions when
running Isle of Berk 1.2.x together with C2ME. This mod declares `isleofberkc2mecompat` as an
optional dependency; it is not required on servers without C2ME for these guards.

## Compatibility

| Component | Scope |
|---|---|
| Minecraft | 1.18.2 |
| Loader | Forge 40.x (developed/tested on 40.3.12) |
| Java | 17 |
| Required target | Isle of Berk 1.2.x |
| Optional targets | IoB Variant Loader 2.7.0, IOB C2ME Compat 1.0.0 |
| Side | Both; protections are server-oriented |

The mixins target production-obfuscated SRG names and pin the exact tested host classes. Verify
call sites again if Isle of Berk or Variant Loader changes version.

## Install and rollback

1. Use Forge 1.18.2 with Java 17 and Isle of Berk 1.2.0.
2. Put `isleofberk-deadlockfix-1.2.6.jar` in `mods/`.
3. If running C2ME alongside Isle of Berk, also install `isleofberk-c2me-compat-1.0.0.jar`.
4. Back up the previous companion jar and confirm startup Mixin application lines.

Rollback: stop the server, restore the previous jar, and restart. No world data is modified by
this companion.

## Build and release

```bash
./gradlew clean build --no-daemon
# Output: build/libs/isleofberk-deadlockfix-1.2.6.jar
```

Local validation jars are developer-supplied, gitignored, and never published. The release
workflow downloads pinned upstream jars, verifies their SHA-512 values, builds the jar, checks the
artifact contents, and publishes the GitHub release on tag push.

## Release status

Published release: **v1.2.6** — fixes the 1.2.5 Skrill guard crash
(`IllegalClassLoadError` from helper `SkrillRetaliationState` living in the `*.mixin` package);
the Skrill retaliation guard now loads and runs. 1.2.5 added the guard and moved the C2ME
worldgen guard to `isleofberk-c2me-compat` 1.0.0.

MIT — see [LICENSE](LICENSE).
