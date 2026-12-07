# IICT Hoop

**An IICT-inspired arcade basketball game built with Java and FXGL.**

[![Java 25](https://img.shields.io/badge/Java-25-orange)](https://openjdk.org/projects/jdk/25/) [![FXGL 25](https://img.shields.io/badge/FXGL-25-2563eb)](https://github.com/AlmasB/FXGL) [![Maven verification](https://github.com/ZenoxXYZ/IICT-Hoop/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/ZenoxXYZ/IICT-Hoop/actions/workflows/ci.yml)

Developed as an Object-Oriented Programming course project in Software Engineering at the Institute of Information and Communication Technology (IICT), Shahjalal University of Science and Technology (SUST).

## Overview

IICT Hoop brings the familiar challenge of an arcade basketball machine into a SUST IICT-inspired setting. From a fixed, first-person-style perspective, players charge each shot, time their release and attempt to score as many baskets as possible before the round ends.

The game combines a simple keyboard control scheme with power-dependent shooting, perspective scaling and a timed scoring system. Its modular Java architecture separates gameplay logic, scoring rules, session state and graphical presentation.

## Features

- **Timing-based shooting:** hold Space to charge the ball and release to shoot.
- **Power-dependent trajectory:** weak shots fall short, well-timed shots reach the rim, and excessive power can cause a miss.
- **Timed challenges:** choose a 30, 60, 90 or 120-second round.
- **Arcade scoring:** earn 10 points per successful basket, with immediate hit/miss feedback.
- **Live HUD:** monitor score, remaining time and shooting power.
- **IICT-themed visuals:** a stationary hoop, layered artwork and a fixed 960 × 540 game scene with simulated depth.
- **Complete round flow:** start from the menu, view results, replay or return to the main menu.

## Getting started

### Prerequisites

| Requirement | Version / notes |
| --- | --- |
| Java Development Kit | JDK 25; Eclipse Temurin recommended |
| Apache Maven | 3.10.2 recommended (project development baseline) |
| Git | Required to clone the repository |
| Desktop environment | Required for the graphical game window |
| Internet connection | Required for the initial Maven dependency downloads |

Ensure Java and Maven are available on `PATH`, and that Maven uses JDK 25:

```sh
java -version
mvn -version
```

Maven resolves FXGL, JavaFX and their required platform dependencies. A separate JavaFX SDK is not required for this configuration.

### Clone the repository

```sh
git clone https://github.com/ZenoxXYZ/IICT-Hoop.git
cd IICT-Hoop
```

If the repository is private, use a GitHub account with access to it.

### Run on Windows

From PowerShell in the repository root:

```powershell
.\launch.cmd
```

The launcher checks that Java and Maven are available, runs Maven verification, and starts the game if verification succeeds.

### Run directly with Maven

From the repository root, use:

```sh
mvn clean verify
mvn javafx:run
```

The Maven launch command is also the alternative to the Windows-specific script on other supported desktop environments. The application entry point is `edu.sust.iict.IICTHoopApp`.

> IICT Hoop is distributed here as a source-based Maven project, not a standalone executable or self-contained JAR. The first launch may take longer while Maven downloads dependencies.

## How to play

1. Select a round duration from the main menu and click **Start round**.
2. Hold **Space** to fill the power meter.
3. Release near the green target region (around 65% power).
4. Score baskets and repeat until the countdown reaches zero.
5. View the final score, then choose **Play again**, **Main menu** or **Exit**.

| Control | Action |
| --- | --- |
| Hold `Space` | Charge shooting power |
| Release `Space` | Shoot the basketball |
| `Esc` | Return to the main menu, ending the current round |
| Mouse | Select durations and activate menu buttons |

**Tip:** the ideal charge is approximately 0.91 seconds. A full power charge takes 1.4 seconds; maximum power is not the ideal shot. Timing matters more than holding the key for as long as possible.

## Technical architecture

The application uses FXGL lifecycle callbacks to coordinate independent gameplay models, scoring rules and JavaFX-based views.

```mermaid
flowchart TD
    A[IICTHoopApp] --> S[Shot]
    A --> G[GameSession]
    A --> R[BasketRule]
    A --> E[ArcadeEnvironment]
    A --> B[Basketball]
    A --> U[GameUI]
    RR[RimRule] -. implements .-> R
    E --> H[Hoop]
    U --> M[MenuPanel]
    U --> P[ResultsPanel]
    M -. extends .-> RP[RoundPanel]
    P -. extends .-> RP
```

| Component | Responsibility |
| --- | --- |
| `IICTHoopApp` | Application lifecycle, keyboard input and coordination |
| `Shot` | Charging, flight state, trajectory and perspective scaling |
| `BasketRule`, `RimRule` | Scoring contract and rim-based basket evaluation |
| `GameSession` | Round duration, countdown, score and state transitions |
| `ArcadeEnvironment`, `Hoop`, `Basketball` | Scene composition, basket geometry and ball rendering |
| `GameUI`, `RoundPanel`, `MenuPanel`, `ResultsPanel` | HUD, reusable panels, menu and results presentation |

### Object-oriented design

- **Encapsulation:** `Shot` and `GameSession` own their private state and expose controlled operations.
- **Abstraction:** `BasketRule` defines a scoring contract; `RoundPanel` abstracts shared panel behavior.
- **Inheritance:** `MenuPanel` and `ResultsPanel` extend `RoundPanel`; `IICTHoopApp` extends FXGL's `GameApplication`.
- **Polymorphism:** the controller uses the `BasketRule` interface, while `GameUI` invokes `refresh()` through a `RoundPanel` reference with the appropriate concrete implementation.
- **Composition:** `ArcadeEnvironment` contains a `Hoop`, and the application coordinates distinct gameplay and presentation objects.

The shooting model is a deterministic, screen-coordinate-based arcade simulation, not a three-dimensional rigid-body physics engine. It blends short-shot and normal landing calculations to preserve both meaningful power differences and a forgiving scoring window.

## Technology stack

| Technology | Purpose |
| --- | --- |
| Java 25 | Application and gameplay logic |
| FXGL 25 | Game lifecycle, input and scene management |
| JavaFX | Graphics and interface controls through FXGL |
| Maven | Dependencies, compilation, testing and launch |
| JUnit Jupiter 5.13.4 | Automated gameplay regression tests |
| GitHub Actions | Continuous build verification |

## Project structure

```text
IICT-Hoop/
├── .github/workflows/ci.yml
├── src/
│   ├── main/
│   │   ├── java/edu/sust/iict/   # Application, gameplay and UI classes
│   │   └── resources/           # Game artwork and resources
│   └── test/
│       └── java/edu/sust/iict/   # GameplayTest and GameSmoke
├── docs/                        # Development and framework records
├── launch.cmd                   # Windows launcher
├── pom.xml                      # Maven configuration
└── README.md
```

## Testing and verification

Run the automated regression suite and build checks:

```sh
mvn clean verify
```

The regression suite covers shooting tolerance, weak-shot travel, perspective scaling, duplicate-score prevention, rim boundaries, invalid input, countdown expiration and restart behavior.

`GameSmoke.java` is a separate desktop integration runner; it is not part of the default headless Surefire test discovery. Manual graphical and keyboard checks remain important when changing gameplay or rendering.

GitHub Actions runs Maven verification with Temurin 25 on pull requests targeting `main` and pushes to `main`.

## Troubleshooting

| Issue | What to check |
| --- | --- |
| `java` or `mvn` not recognized | Add the JDK and Maven `bin` directories to `PATH`, then reopen the terminal. |
| Compiler release error | Confirm that `mvn -version` reports Java 25; correct `JAVA_HOME` if needed. |
| Dependency download failure | Check internet access and Maven repository connectivity. |
| Launch command fails | Run from the directory containing `pom.xml`; inspect the Maven error output. |
| Shots consistently miss | Release Space around 65% power instead of charging to maximum. |

## Project context

IICT Hoop was developed collaboratively as a university OOP game project, with feature-specific commits, pull requests, code review and regression testing. The repository's development records document its earlier planning and framework setup; this README describes the implemented game.

---

**IICT Hoop** · Software Engineering · IICT · Shahjalal University of Science and Technology
