# IICT-Hoop
A Java OOP arcade basketball game set in SUST IICT

## Current status

Planned student project: IICT Hoop. WS00 prepares repository governance and build
infrastructure only. No game classes, gameplay, graphical game interface, or
tests are implemented in this foundation. There is no runnable game entry point.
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

- JDK 21 recommended for parity with CI. JDK 25 may compile with release 21.
- Maven 3.10.2 in the supplied environment; confirm Maven works on both machines.
- Git; VS Code is optional. Open the repository folder containing pom.xml.
- Network access for Maven's first dependency/plugin downloads.

Java release 21 is provisional until the teammate and submission runtime are
confirmed. Swing and Java2D come with the JDK; no extra UI dependency is needed.

## Build

From the repository root in PowerShell:

```powershell
java -version
mvn -version
mvn clean verify
```

If Maven is not on PATH, use the installed executable directly:

```powershell
& 'D:\JAVA GAME PROJECT\Important packages\apache-maven-3.10.2\bin\mvn.cmd' clean verify
```

That installation path is specific to one machine. Each student should configure
their own PATH/JAVA_HOME and verify the JDK reported by `mvn -version`.
With no Java files or tests, a successful build verifies only initial build
configuration. It proves no gameplay behavior or runtime compatibility.
Any generated empty JAR is not a playable game. Launch/package instructions
will be added after students independently implement the application.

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
Temurin 21 and `mvn -B clean verify`.

Follow [AGENTS.md](AGENTS.md): AI may explain existing code and Java APIs, review
student code, teach through unrelated examples, and help fix specific bugs with
line-by-line explanations. AI must not implement game features or gameplay.
No AI commit, push, merge or repository settings changes without explicit approval.

For the full foundation explanation, line-by-line configuration walkthroughs,
local verification record, and next commands, read
[docs/WS00-foundation.md](docs/WS00-foundation.md).
