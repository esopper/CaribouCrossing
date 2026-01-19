# Caribou Crossing

**Caribou Crossing** is a Frogger-inspired endless runner originally developed in **2014–2015** using **libGDX** and Java. The game shipped on **Android** and was available on the Google Play Store for a period of time before being retired due to lack of ongoing maintenance.

This repository is published as a **legacy portfolio piece**. It reflects the original architecture and gameplay systems, with light cleanup applied to improve readability, remove secrets/build artifacts, and make the code safe and intentional to share publicly — without rewriting or modernizing the tech stack.

---

## Gameplay Overview

Players control a caribou attempting to cross continuously scrolling lanes of traffic.  
The goal is simple: **survive as long as possible and maximize your score**.

Core mechanics include:
- Frogger-style lane crossing with continuous downward scrolling
- Procedural lane/vehicle recycling for endless gameplay
- Collision detection with moving hazards
- Score tracking and persistent high score storage
- Menu, tutorial, and game-over flows
- Sound effects with user-configurable audio preferences

---

## Screenshots

Screenshots from the original Android release are preserved for reference:

![Gameplay Screenshot](screenshots/Screenshot_2015-05-28-07-20-57.png)

(Additional screenshots are available in the `screenshots/` directory.)

---

## Technical Overview

### Tech Stack
- **Java**
- **libGDX** (cross-platform game framework)
- Android launcher for mobile deployment
- Desktop launcher for local testing/debugging

This project predates modern libGDX and Android tooling conventions and intentionally **does not** attempt to upgrade them.

---

## Architecture & Design

The project follows a classic libGDX multi-module layout, separating platform-specific launchers from cross-platform game logic.

### Key Design Concepts
- **World / Renderer separation**  
  - `GameWorld` owns game state and update logic  
  - `GameRenderer` handles all drawing responsibilities

- **Scrolling entity system**  
  - Shared `Scrollable` base class for all vertically moving entities  
  - Centralized `ScrollHandler` responsible for recycling lanes and vehicles

- **Centralized configuration**  
  - Layout dimensions, tuning values, and thresholds live in `CCConfig`  
  - Avoids magic numbers scattered across game logic and rendering code

- **Data-driven rendering**  
  - Lanes, grass strips, and vehicles are rendered using arrays/loops rather than hard-coded individual fields  
  - This was refactored specifically to reduce duplication while preserving behavior

---

## Project Structure

```
CaribouCrossing/
├── core/                # Cross-platform game logic
│   ├── gameobjects/     # Player, vehicles, lanes, scrolling entities
│   ├── gameworld/       # Game state + renderer
│   ├── cchelpers/       # Assets, input handling, config, preferences
│   └── test/            # Lightweight unit tests for pure logic
│
├── android/             # Android launcher (legacy integrations removed)
├── desktop/             # Desktop launcher for local testing
├── screenshots/         # Screenshots from original release
└── README.md
```

---

## Testing

This repo includes **lightweight JUnit tests** for pure logic components (e.g., scrolling behavior).

These tests are intentionally limited in scope:
- No rendering
- No platform dependencies
- No mocking frameworks

The goal is to demonstrate **testable game logic separation**, not full engine-level test coverage.

---

## Third-Party Integrations (Historical)

The original Android release included:
- Interstitial ads (Chartboost)
- Google Play Games achievements / leaderboards

All credentials, tokens, and provider-specific keys have been **removed** from this repo.  
The integration points remain only as structural references and are disabled by default.

---

## Build Notes

⚠️ **Legacy Tooling Warning**

This project uses Gradle, Android, and libGDX versions consistent with its original development period (2014–2015).

It may require:
- An older JDK
- Legacy Android SDK tooling

The code is published primarily for **review and architectural evaluation**, not as a turnkey modern build.

---

## What I’d Do Differently Today

If rebuilding this project with modern tooling, I would:
- Further data-drive lane and vehicle configuration
- Introduce ECS-style entity management
- Modernize rendering and asset pipelines
- Expand automated test coverage for core gameplay rules

Those changes are intentionally **out of scope** for this archival version.

---

## Portfolio Context

Caribou Crossing demonstrates:
- Shipping a complete mobile game
- Managing real gameplay loops and state transitions
- Designing reusable scrolling systems
- Structuring a non-trivial libGDX project
- Writing maintainable game logic under real constraints

It represents an early but meaningful milestone in my software engineering journey.

---

## License

All rights reserved unless otherwise noted.  
This repository is shared for educational and portfolio review purposes.
