# IOB Deadlock Fixes 1.2.5

Forge 1.18.2 / Java 17 companion for Isle of Berk 1.2.0.

## Changes in 1.2.5

- Added **Skrill retaliation guard**: `Skrill.m_6469_` no longer recurses to `StackOverflowError`
  when two Skrills retaliate against each other. The first retaliation still lands; a nested
  retaliation is skipped.
- **Moved the C2ME world-generation chunk deadlock guard** (`ADragonBase.isWaterBelow()`) to the
  separate companion **IOB C2ME Compat 1.0.0** (`isleofberk-c2me-compat-1.0.0.jar`, modId
  `isleofberkc2mecompat`, GitHub
  https://github.com/Vonix-Network/isleofberk-c2me-compat).
- Retained the 1.2.4 dragon target-event and living-update event guards and the optional IoB
  Variant Loader ownerless `AltFollowGoal` guard.

## Install

- Put `isleofberk-deadlockfix-1.2.5.jar` in `mods/` alongside Isle of Berk 1.2.0.
- If running C2ME alongside Isle of Berk, also install `isleofberk-c2me-compat-1.0.0.jar`.
- Server-side protections; clients do not need either companion jar.

## Requirements

- Minecraft 1.18.2
- Forge 40.x (tested on 40.3.12)
- Java 17
- Isle of Berk 1.2.0 (required)
- IoB Variant Loader 2.7.0 (optional; guard inactive when absent)
- IOB C2ME Compat 1.0.0 (optional companion for C2ME servers)

Artifact: `isleofberk-deadlockfix-1.2.5.jar`

The jar contains no upstream mod code or assets. Rollback is restoring the previous
`isleofberk-deadlockfix` jar and restarting; no world data is modified.
