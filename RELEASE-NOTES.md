# IOB Deadlock Fixes 1.2.6

Forge 1.18.2 / Java 17 companion for Isle of Berk 1.2.0.

## Changes in 1.2.6

- **Fixed the 1.2.5 Skrill crash**: `SkrillRetaliationState` was in the `*.mixin` package, so the
  first time the Skrill retaliation path ran Mixin threw
  `IllegalClassLoadError: network.vonix.isleofberkdeadlockfix.mixin.SkrillRetaliationState is in
  a defined mixin package network.vonix.isleofberkdeadlockfix.mixin.* ... and cannot be
  referenced directly` and took the server down. The helper now lives in
  `network.vonix.isleofberkdeadlockfix.state`; the guard behavior is unchanged (first retaliation
  lands, nested retaliation is skipped).
- Release validation now fails if any class under `.../mixin/` is not a registered mixin in one of
  the mixin configs, so a helper cannot be placed in the mixin package again.

Everything from 1.2.5 is retained: the Skrill retaliation guard, the dragon target-event and
living-update event guards, and the optional IoB Variant Loader ownerless `AltFollowGoal` guard.
The C2ME worldgen guard remains in the separate **IOB C2ME Compat 1.0.0** companion
(`isleofberk-c2me-compat-1.0.0.jar`, modId `isleofberkc2mecompat`, GitHub
https://github.com/Vonix-Network/isleofberk-c2me-compat).

## Install

- Put `isleofberk-deadlockfix-1.2.6.jar` in `mods/` alongside Isle of Berk 1.2.0 (replace any
  earlier `isleofberk-deadlockfix-1.2.5.jar` — do not keep both).
- If running C2ME alongside Isle of Berk, also install `isleofberk-c2me-compat-1.0.0.jar`.
- Server-side protections; clients do not need either companion jar.

## Requirements

- Minecraft 1.18.2
- Forge 40.x (tested on 40.3.12)
- Java 17
- Isle of Berk 1.2.0 (required)
- IoB Variant Loader 2.7.0 (optional; guard inactive when absent)
- IOB C2ME Compat 1.0.0 (optional companion for C2ME servers)

Artifact: `isleofberk-deadlockfix-1.2.6.jar`

The jar contains no upstream mod code or assets. Rollback is restoring the previous
`isleofberk-deadlockfix` jar and restarting; no world data is modified.
