# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.6.0] - 2026-12-11

- Added a Fabric build for Minecraft 26.4. The ban overlay and configuration screen use the updated GUI rendering API.
- Updated command registration for 26.4 so worlds load with the mod installed and both `/simpledeathbans` and `/sdb` retain their level-four operator requirement.

## [1.5.0] - 2026-12-11

- Added a Fabric build for Minecraft 26.3. The unbound configuration shortcut and frozen-player input handling now use Minecraft's key codes across the input backend change.
- The 26.2, 26.3 and 26.4 builds allow menu and chat keys during a freeze. Unbanning the player also clears their single-player freeze and its saved timer while preserving the death tier.
- Restored the missing model that displays the Void Crystal Totem’s existing texture.

## [1.4.0] - 2026-06-25

### Added
- **Minecraft 26.2 Support** - Full compatibility with Minecraft 26.2 (unobfuscated runtime, Java 25)
  - Updated to Fabric API 0.153.0+26.2 and ModMenu 20.0.0-beta.4

### Changed
- 26.2 is now the primary build target; multi-version builds cover 1.21.9, 1.21.10, 1.21.11, 26.1, and 26.2
- **Screen API** - Adapted to 26.2 via a new `ScreenCompat` helper (`Minecraft.setScreen` → `setScreenAndShow`; `Minecraft.screen` field → `Minecraft.gui.screen()`)
- **Lightning entity type** - `EntityType.LIGHTNING_BOLT` → `EntityTypes.LIGHTNING_BOLT` for 26.2 (used by Ghost Echo and the Resurrection ritual)

### Technical
- Multi-version support expanded: 1.21.9, 1.21.10, 1.21.11, 26.1, **26.2**
- Server-side logic (ban data, soul link, shared health, networking, mixins) needed no changes — reuses the existing `>=26.1` Stonecutter conditionals; verified on both a dev client and a dedicated server

## [1.3.0] - 2026-03-26

### Added
- **Minecraft 26.1 Support** - Full compatibility with the latest Minecraft version
  - Adapted to MC 26.1's unobfuscated runtime (no mappings required, Java 25)
  - Updated to Fabric API 0.144.3+26.1
  - Updated to ModMenu 18.0.0-alpha.7

### Changed
- **Rendering API** - Updated to MC 26.1's new rendering pipeline (`GuiGraphicsExtractor`, `extractRenderState`, `text`/`centeredText`)
- **Creative Tab API** - Migrated to Fabric's `CreativeModeTabEvents` (replaces `ItemGroupEvents`) for 26.1
- **Networking API** - Updated to 26.1's `serverboundPlay`/`clientboundPlay` payload registration
- **HUD Rendering** - Migrated to `HudElementRegistry` for 26.1 (replaces `HudRenderCallback`)
- **Player Messages** - Updated to 26.1's `sendSystemMessage`/`sendOverlayMessage` (replaces `displayClientMessage`)
- **Keybinding API** - Migrated to `KeyMappingHelper` for 26.1 (replaces `KeyBindingHelper`)

### Technical
- Multi-version support expanded: 1.21.9, 1.21.10, 1.21.11, **26.1**
- Stonecutter conditionals for all version-specific API differences
- Cloth Config excluded for 26.1 (not yet available); fallback config screen used
- Fabric Loom updated to 1.15.5

## [1.2.1] - 2026-01-01

### Added
- **Enable Death Bans Toggle** - Master switch to disable the ban system entirely while keeping other features active
- **Soul Link Share Hunger** - Optional hunger sharing between soul-linked partners (shares both hunger loss AND gain from eating)
- **Shared Health Share Hunger** - Optional server-wide hunger sharing (shares both hunger loss AND gain from eating)

### Changed
- **Config Sync** - All new options properly sync between client and server

### Fixed
- **Hunger Sharing** - Now properly shares hunger gain (from eating) in addition to hunger loss

## [1.2.0] - 2025-12-15

### Added
- **Shared Health System** - Server-wide damage sharing where all players share damage
- **Shared Health Death Pact** - Lethal damage to any player kills all players instantly
- **Shared Health Totem Logic** - Configurable totem behavior (save all vs save self only)
- **Soul Link Totem** - New craftable item required for manual soul linking
  - Recipe: Amethyst Shards + Eyes of Ender + Totem of Undying
  - Prevents conflicts with other mods using shift+right-click
- **Void Crystal Totem** - New item to sever soul links with penalties
  - Recipe: End Crystals + Soul Link Totem
  - Increases ban tier and applies cooldowns
- **Single-Player Freeze System** - Immersive death handling for single-player worlds
  - Full-screen overlay with animated countdown timer
  - Complete player immobilization with damage immunity
  - Auto-respawn when ban timer expires
  - Toggleable via config

### Changed
- **Config UI** - Replaced broken sliders with reliable text fields in Cloth Config
- **Config Tooltips** - Enhanced with multi-line explanations and color-coded warnings
- **Soul Link** - Manual mode now requires holding Soul Link Totem
- **Mutual Exclusivity** - Shared Health overrides Soul Link when enabled

### Fixed
- **Shared Health Damage Calculation** - Corrected percentage calculation
- **Duplicate Soul Link Messages** - Added cooldown to prevent spam
- **Soul Link Totem Protection** - Fixed all totem save scenarios
- **Resurrection Ritual** - Fixed message formatting and colors
- **Config Permission Check** - Non-operators can now view but not modify settings
- **Single-Player Config Sync** - Disabling mod immediately clears ban state

### Technical
- Multi-version support via Stonecutter (1.21.9, 1.21.10, 1.21.11)
- Version-specific item models for cross-version compatibility
- Added SharedHealthMixin for server-wide death handling

## [1.1.0] - 2025-12-13

### Added
- **Manual Soul Linking** - Shift+right-click another player to request a soul link (requires mutual consent)
- **Pending Link Requests** - Both players must accept for a soul link to form
- **Soul Link Status Messages** - Context-aware feedback when interacting with linked/unlinked players
- **Config Validation** - Automatic clamping of config values to valid slider ranges
- **Network Packet System** - Client-server communication for keybind actions

### Fixed
- **Single-Player Death Handling** - Now properly saves world and returns to title screen instead of allowing respawn
- **Soul Link Totem Protection** - Totem of Undying now correctly saves your partner from death
- **Stack Overflow Crash** - Fixed infinite recursion in cross-handler damage sharing
- **Command Permissions** - All commands now properly require OP Level 4
- **Fallback Config Keybinds Button** - Now navigates directly to KeybindsScreen
- **Max Ban Tier Slider** - Now uses -1 = Infinite (matching Cloth Config behavior)
- **Config Slider Corruption** - Values outside slider ranges no longer break the UI

### Changed
- **Soul Link Manual Mode** - Now requires mutual consent (both players must shift+click each other)
- **Damage Share Tracking** - Added DamageShareTracker utility to prevent recursive damage loops
- **SimpleFallbackConfigScreen** - Complete overhaul with improved slider handling and navigation

### Technical
- Added LivingEntityMixin for soul link totem interception
- Added DamageShareTracker utility class
- Added ModNetworking for client-server packet handling
- Improved SoulLinkManager with pending request system

## [1.0.0] - 2025-12-13

### Added
- Progressive ban system with configurable tier-based duration
- Soul Link feature for player pairing with shared damage and death pact
- Mercy Cooldown system rewarding active gameplay with tier reduction
- Nemesis Multiplier for differentiated PvP/PvE ban penalties
- Altar of Resurrection endgame ritual with Resurrection Totem crafting
- Ghost Echo cosmetic effects on player death
- Full command suite for ban management and soul link administration
- JSON configuration with in-game editing support
- ModMenu integration with optional Cloth Config support
- Fallback configuration screen for vanilla-compatible setup

### Technical
- Multi-version support: Minecraft 1.21.9, 1.21.10, 1.21.11
- Built with Stonecutter for separate version-specific JARs
- Requires Fabric Loader 0.18.0+
- Java 21 required
