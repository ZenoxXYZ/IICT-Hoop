# IICT-Hoop
A Java OOP arcade basketball game set in SUST IICT

## Current status

WS00 is merged through PR #1. The FXGL transition lost with the local checkout
was reconstructed on 28 November 2026, including balanced workstream ownership.
The final framework alignment uses Java 25, FXGL 25 and JavaFX 25.0.1.
No game classes, gameplay, graphical game interface or tests are implemented.
There is no runnable game entry point.
Submission: 3 December 2026. CP lab final: 5 December 2026.

## Planned features

- SUST IICT interior with fixed first-person low-angle 2.5D perspective and
  stationary camera/hoop.
- Keyboard hold-and-release shooting, power and timing; ten points per basket.
- Single-player first, then simultaneous offline two-player competition.
- Rounds of 30, 60, 90 or 120 seconds; visible score/countdown.
- Results, winner/tie presentation, restart and menu navigation.
- Sequential multiplayer only as a separately recorded contingency decision.

Requirements and marking weights are in [problem.md](problem.md). Students own
the design in [plan.md](plan.md), workstream progress in [execute.md](execute.md),
and actual verification evidence in [review.md](review.md).

## Prerequisites

- Temurin JDK 25 (LTS) for the configured compiler target, local runtime and CI.
- Maven 3.10.2 in the supplied environment; confirm Maven works on both machines.
- Git; VS Code is optional. Open the repository folder containing pom.xml.
- Network access for Maven's first dependency/plugin downloads.

The selected stack is Java release 25, FXGL 25 and transitive JavaFX 25.0.1,
replacing the planned Swing/Java2D approach. FXGL builds on JavaFX's rendering
and UI facilities. Maven supplies JavaFX and the host platform's native libraries;
this Maven setup does not require a separate JavaFX SDK. Avoid direct JavaFX
version overrides and hardcoded Windows classifiers.

The [official FXGL 25 release](https://github.com/AlmasB/FXGL/releases/tag/25)
sets Java 25 and JavaFX 25.0.1 as its baseline. Maven Central's published artifact
was checked before the upgrade. The installed Temurin 25.0.3 matches this Java
baseline; no additional JDK installation is required here. Both students still
need to confirm their machines and the submission runtime.

## Build

From the repository root in PowerShell:

```powershell
java -version
mvn -version
mvn -B dependency:tree
mvn -B clean verify
```

If Maven is not on PATH, use the installed executable directly:

```powershell
$taskMaven = 'D:\JAVA GAME PROJECT\Important packages\apache-maven-3.10.2-bin\apache-maven-3.10.2\bin\mvn.cmd'
& $taskMaven -version
& $taskMaven -B dependency:tree
& $taskMaven -B clean verify
```

That installation path is specific to one machine. Each student should configure
their own PATH/JAVA_HOME and verify the JDK reported by `mvn -version`.
With no Java files or tests, a successful build verifies only initial build
configuration. It proves no gameplay behavior or runtime compatibility.
Any generated placeholder-only JAR is not a playable game. No game entry point
or launch plugin is configured. Launch and packaging options are explained in
[docs/FXGL-transition.md](docs/FXGL-transition.md), without choosing game architecture.

## Verification status

- Historical, 27 November: the FXGL 21.1 transition build and external official
  UI sample compilation, visible window/text and normal shutdown passed on
  JDK 25. These are historical results from the earlier session.
- Historical recovery checks, earlier on 28 November: Maven 3.10.2 on Temurin 25.0.3 resolved
  FXGL 21.1 and JavaFX 21.0.1 with no mixed JavaFX versions; repository
  `mvn -B clean verify` passed with exit 0. The official external
  UI sample was recompiled at release 21, visibly displayed Hello World and
  closed with Maven exit 0. Repository build evidence is recorded in review.md.
- Final alignment checks, 28 November: FXGL 25 resolved with all selected JavaFX
  artifacts at 25.0.1; `clean verify` passed on Temurin 25.0.3 / Maven 3.10.2.
  The official FXGL 25 external UI sample compiled with release 25, visibly
  displayed Hello World and closed normally with Maven exit 0.
- Gluon Attach's JavaFX graphics 20.0.2 requests are omitted in favor of 25.0.1;
  their metadata produces six nonfatal warnings. A native-access warning appeared
  at sample launch. No critical error or Unsafe warning was observed in this
  FXGL 25 run; older warnings remain in the historical records.
- Full game behavior on Java 25, teammate verification, submission runtime,
  gameplay acceptance and Java 25 FXGL Linux CI remain UNVERIFIED. Historical
  WS00 CI predates FXGL.

## Standard Maven layout

| Directory | Purpose |
| --- | --- |
| src/main/java | Student-authored production Java source |
| src/main/resources | Production resources/assets |
| src/test/java | Student-authored test Java source |
| src/test/resources | Test resources |
| target | Generated build output; ignored by Git |

Git tracks files, not empty directories. Empty `.gitkeep` placeholders preserve
the four source/resource directories in a clone; they have no Java behavior.
Remove a placeholder once its directory contains real tracked files.

## Collaboration and academic integrity

Both students clone the same GitHub repository and use the committed pom.xml
and directory layout. Do not share local JDK/Maven installation folders. Agree
contracts in plan.md, work on separate task branches, run verification, and
review pull requests into main. Commit feature-specific student-authored changes
with clear messages. CI runs on PRs targeting main and pushes to main, using
Temurin 25 and `mvn -B clean verify`.

Follow [AGENTS.md](AGENTS.md): AI may explain existing code and Java APIs, review
student code, teach through unrelated examples, and help fix specific bugs with
line-by-line explanations. AI must not implement game features or gameplay.
No AI commit, push, merge or repository settings changes without explicit approval.

The current permanent workspace is `D:\JAVA GAME PROJECT\IICT-Hoop`.
[docs/WS00-foundation.md](docs/WS00-foundation.md) is a historical handoff; its
copied-workspace and Maven paths describe that earlier session only. Current
configuration, line-by-line POM explanation, JDK setup and sample commands are
in [docs/FXGL-transition.md](docs/FXGL-transition.md).
