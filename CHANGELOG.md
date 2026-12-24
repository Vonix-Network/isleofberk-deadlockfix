# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.2.6] - 2026-12-24

### Fixed

- **Skrill retaliation guard crash (`IllegalClassLoadError`)**: the helper
  `SkrillRetaliationState` sat inside the `network.vonix.isleofberkdeadlockfix.mixin` package,
  which Mixin refuses to let a mixin reference directly, so the first Skrill retaliation on a
  live server threw `IllegalClassLoadError` and took the server down. Moved the helper to
  `network.vonix.isleofberkdeadlockfix.state` and updated `SkrillRetaliationGuardMixin`. Guard
  behavior is unchanged (first retaliation lands, nested retaliation is skipped).

### Added

- Release validation now rejects any class under `network/vonix/isleofberkdeadlockfix/mixin/`
  that is not listed in one of the mixin configs, preventing helpers from re-entering the mixin
  package.

## [1.2.5] - 2026-12-16

### Added

- **Skrill retaliation guard** (`SkrillRetaliationGuardMixin`): redirects the outgoing
  `LivingEntity.hurt` call inside `Skrill.m_6469_` with a per-thread one-retaliation guard,
  preventing two Skrills from recursing into `StackOverflowError`.

### Changed

- Moved the C2ME/worldgen `ADragonBase.isWaterBelow()` deadlock guard out of this mod into the
  dedicated **IOB C2ME Compat** companion (`isleofberk-c2me-compat` 1.0.0, modId
  `isleofberkc2mecompat`). Install both companions when running Isle of Berk with C2ME.
- Added optional `isleofberkc2mecompat` dependency metadata and updated the mod description.

## [1.2.4] - 2026-12-12

### Added

- `ForgeHooksMixin`: skips `ForgeHooks.onLivingUpdate` for `ADragonBase` entities (dragon
  living-update event crash path).
- `ADragonBaseMixin` target-setter redirect, `DragonFeedTamingGoalMixin`, `MobTargetAccessor`,
  and `ADragonBaseTargetInvoker` (dragon target-event crash path).
- C2ME-compatible worldgen guard uses the actual Forge server thread rather than a
  `Worker-Main` thread-name prefix.

## [1.2.3] - 2026-12-11

### Fixed

- Corrected the dragon feed-taming redirect handler receiver type and covered the non-null
  target setter through the original `ADragonBase` invoker.

## [1.2.2] - 2026-12-11

### Added

- Dragon-feed taming-goal target redirect (null clears bypass the event path; non-null targets
  use the original setter).

## [1.2.1] - 2026-12-10

### Fixed

- C2ME worker-pool deadlock path: compare the calling thread with the actual current Forge
  server thread instead of matching only `Worker-Main`.

## [1.2.0] - 2026-10-10

### Added

- Bundled the optional IoB Variant Loader 2.7.0 ownerless-follow-goal guard
  (`AltFollowGoal` `m_8036_` reject, `m_8037_` stop navigation + cancel) into the single
  published artifact under a soft `@Pseudo` mixin config.

### Verified

- Bytecode-verified against `iobvariantloader-2.7.0-all.jar`: `tamable : ADragonBase`,
  `navigation : PathNavigation`, and `m_8036_()Z` / `m_8037_()V` exist with the guarded paths.

## [1.1.2] - 2026-08-12

### Changed

- Regular release artifacts exclude the optional Variant Loader adapter and dependency.
- Release validation asserts the regular artifact is Isle of Berk-only.

## [1.1.1] - 2026-08-04

### Fixed

- Added ownerless activation protection through `canUse()Z` and ownerless tick cancellation
  through `tick()V`.
- Kept the target goal's captured navigation field as the ownerless-stop target.

## [1.1.0] - 2026-08-04

### Added

- Optional `AltFollowGoal` ownerless-state guard for IoB Variant Loader 2.6.4.
- Preserved the existing worldgen `ADragonBase.isWaterBelow()` deadlock guard.

## [1.0.1] - 2026-06-25

### Fixed

- Added `pack.mcmeta` (pack_format 8, MC 1.18.2) so Forge registers the jar correctly.

## [1.0.0] - 2026-06-24

### Added

- Initial `ADragonBase.isWaterBelow()` `Worker-Main` world-generation deadlock guard for
  Forge 1.18.2.

[1.2.6]: https://github.com/Vonix-Network/isleofberk-deadlockfix/compare/v1.2.5...v1.2.6
[1.2.5]: https://github.com/Vonix-Network/isleofberk-deadlockfix/compare/v1.2.0...v1.2.5
[1.2.0]: https://github.com/Vonix-Network/isleofberk-deadlockfix/releases/tag/v1.2.0
[1.1.2]: https://github.com/Vonix-Network/isleofberk-deadlockfix/compare/v1.1.1...v1.1.2
[1.1.1]: https://github.com/Vonix-Network/isleofberk-deadlockfix/compare/v1.1.0...v1.1.1
[1.1.0]: https://github.com/Vonix-Network/isleofberk-deadlockfix/releases/tag/v1.1.0
[1.0.1]: https://github.com/Vonix-Network/isleofberk-deadlockfix/compare/v1.0.0...v1.0.1
[1.0.0]: https://github.com/Vonix-Network/isleofberk-deadlockfix/releases/tag/v1.0.0
