# WS00 foundation walkthrough and handoff

## Location and inspection

The session began in `C:\Users\Lenovo\Documents\Codex\2026-11-26\new-chat`,
which was not a Git repository. The existing repository was found at
`D:\JAVA GAME PROJECT\IICT-Hoop`, on `setup/ws00-project-setup`, with origin
`https://github.com/ZenoxXYZ/IICT-Hoop.git` and HEAD `09739f0` (Initial commit).
Only README.md and .gitignore were present as tracked project files.

The D: checkout could be read but was outside this session's writable roots;
Git working-tree inspection there also failed with permission/work-tree errors.
A local clone attempt failed with an MSYS permission error. A filesystem copy
of the existing repository, including its Git metadata and working files, was
therefore made into the session workspace. The copied checkout reported a clean
working tree before edits. No remote fetch was performed; freshness relative to
GitHub is unverified. The original D: checkout was not modified.

All foundation changes are in this working copy:
`C:\Users\Lenovo\Documents\Codex\2026-11-26\new-chat\IICT-Hoop`.
Its branch is `chore/ws00-project-setup`, created from the copied current HEAD.
The main ref is unchanged. Nothing was committed, staged, pushed or merged;
repository settings were not changed. Open this working copy in VS Code to
review it; the D: checkout does not contain these foundation edits.

## Files and purpose

| File | Purpose |
| --- | --- |
| AGENTS.md | Mandatory AI authorship limits, honest evidence, focused bug help, explicit approval for commits/pushes |
| problem.md | Approved scope, assessment weights, OOP/style obligations and dates |
| plan.md | Unfilled student-owned design tables; no generated game architecture |
| execute.md | Provisional owners, dependencies and acceptance; single-player first gate |
| review.md | Compilation, unit/manual/integration, PR, bug, contribution, OOP and release templates |
| README.md | Preserves original description and adds accurate planned scope, prerequisites, layout and build instructions |
| pom.xml | Maven identity, encoding, release target, test dependency and build plugin versions |
| .github/workflows/ci.yml | Read-only CI for PRs into main and pushes to main |
| .gitignore | Preserves existing rules and adds Maven, IDE and OS output exclusions |
| src/main/java/.gitkeep | Keeps production-source directory present in Git |
| src/main/resources/.gitkeep | Keeps production-resource directory present in Git |
| src/test/java/.gitkeep | Keeps test-source directory present in Git |
| src/test/resources/.gitkeep | Keeps test-resource directory present in Git |
| docs/WS00-foundation.md | This walkthrough and actual verification handoff |

Git stores files, not empty directories. `.gitkeep` is a conventional empty
placeholder, not a Java class or special Git command. Maven may copy resource
placeholders into output; they have no gameplay behavior. Remove them when real
tracked files populate those directories. No Java sources or tests were added.

## pom.xml, every line

Line numbers refer to the accompanying pom.xml. Closing tags end the named XML
element; indentation shows nesting and does not change configuration.

| Line | Explanation |
| ---: | --- |
| 1 | XML declaration; the POM text uses UTF-8. |
| 2 | Opens project and identifies Maven's POM namespace. |
| 3 | Declares the XML Schema Instance namespace used on line 4. |
| 4 | Associates the POM namespace with Maven's schema and ends the opening project tag. |
| 5 | POM model format 4.0.0; this is not the installed Maven version. |
| 6 | Group ID edu.sust.iict identifies the organization/package-style coordinates. |
| 7 | Artifact ID iict-hoop identifies the build artifact. |
| 8 | 0.1.0-SNAPSHOT identifies a development version, not a final release. |
| 9 | Opens named build properties. |
| 10 | Sets source/resource text encoding to UTF-8. |
| 11 | Sets reporting output encoding to UTF-8 for report tools that use it. |
| 12 | Sets Java release 21, provisionally; Compiler Plugin reads this standard property. |
| 13 | Ends properties. |
| 14 | Opens dependencies. |
| 15 | Opens the sole direct dependency. |
| 16 | JUnit Jupiter's group. |
| 17 | junit-jupiter supplies the JUnit 5 API, parameterized-test support and engine transitively. |
| 18 | Pins stable JUnit 5.13.4; no dynamic version range. |
| 19 | Test scope: used for compiling/running tests, not production code. |
| 20 | Ends this dependency. |
| 21 | Ends dependencies. |
| 22 | Opens build configuration. |
| 23 | Opens plugins bound to Maven's build lifecycle. |
| 24 | Opens compiler plugin declaration. |
| 25 | Official Maven plugins group. |
| 26 | Compiler Plugin handles production and test source compilation. |
| 27 | Pins Compiler Plugin 3.14.1. |
| 28 | Ends compiler plugin. |
| 29 | Opens test runner plugin declaration. |
| 30 | Official Maven plugins group. |
| 31 | Surefire runs discovered unit tests with JUnit Platform support. |
| 32 | Pins Surefire 3.5.4. |
| 33 | Ends test runner plugin. |
| 34 | Ends plugins. |
| 35 | Ends build. |
| 36 | Ends project. |

Packaging defaults to JAR. Standard source/resource locations are Maven defaults,
so there are no custom source-directory settings. No application main class,
manifest entry point, launcher plugin, UI dependency or cloud framework is set.
Swing and Java2D are part of the JDK's java.desktop module. Maven's default
lifecycle provides clean, resources, JAR and other plugins; WS00 pins the
compiler and test plugins explicitly as requested. It is not a fully pinned
Maven distribution or offline dependency bundle.

`clean` removes prior target output; `verify` runs the lifecycle through
compilation, unit testing, packaging and applicable verification checks. No
integration-test runner is configured. A successful empty build is only a build
configuration check. Surefire reporting no tests is not test coverage.

## CI, every line

| Line | Explanation |
| ---: | --- |
| 1 | Human-readable workflow name. |
| 2 | Opens the event triggers. |
| 3 | Enables ordinary pull_request events. |
| 4 | Filters PRs by their target branch main. |
| 5 | Enables push events. |
| 6 | Filters pushes to main; feature-branch pushes alone do not trigger this workflow. |
| 7 | Opens workflow token permissions. |
| 8 | Grants read access to repository contents; unspecified permissions are none. |
| 9 | Opens jobs. |
| 10 | Names this job verify. |
| 11 | Uses a GitHub-hosted Ubuntu runner. |
| 12 | Opens the ordered list of steps. |
| 13 | Checkout step display name. |
| 14 | Runs actions/checkout major version 7. |
| 15 | Opens checkout inputs. |
| 16 | Avoids persisting checkout credentials for later commands. |
| 17 | JDK setup step display name. |
| 18 | Runs actions/setup-java major version 6. |
| 19 | Opens setup-java inputs. |
| 20 | Selects Eclipse Temurin distribution. |
| 21 | Installs/selects JDK 21 for the build, independent of local JDK 25. |
| 22 | Maven verification step display name. |
| 23 | Runs clean verify in batch mode (-B) without interactive prompts. |

These majors follow the official action documentation checked during WS00.
Major tags allow compatible action updates; they are not immutable commit pins.
There is no deployment, publishing, automatic commit, or push step. GitHub CI
remains UNVERIFIED until the students approve committing/pushing and a matching
event actually runs the workflow. CI on Linux checks the portable build; later
graphical gameplay still needs manual verification on the target Windows system.

## Java 25 compiling for Java 21

The installed JDK runs Maven and supplies javac. Java 25's `javac --help` lists
21 among supported release targets. With `maven.compiler.release=21`, compilation
uses Java 21 language rules, Java 21 public platform APIs and Java 21-compatible
bytecode. Java 25-only syntax/APIs should therefore fail compilation. This does
not install a Java 21 runtime or prove game behavior there. Tests run on the
JDK running Maven (25 locally, 21 in CI). Actual runtime and dependency
compatibility must still be checked once students add code.

## Both students using the project

Each student uses their own clone of the same repository, installs a compatible
JDK and Maven, opens the folder containing pom.xml in VS Code, checks
`java -version` and `mvn -version`, and runs `mvn clean verify`. Do not commit
machine-specific installation paths or IDE settings. The shared POM supplies
the same compiler target, dependency versions and test runner. The standard
layout makes source, resources and tests predictable on both machines.

Before splitting game implementation, jointly fill plan.md with student-authored
responsibilities and interface contracts. Use different task branches, focused
commits, pull requests and peer review. Update execute.md only with actual
progress and review.md only with real evidence. CI repeats the common build in
a separate environment. Both students must explain their code and understand
integration for the onsite and viva assessment.

## Actual verification, 26 November 2026 (Asia/Dhaka)

| Check | Actual outcome |
| --- | --- |
| Copied checkout status before edits | Clean; setup/ws00-project-setup |
| Active branch for edits | chore/ws00-project-setup |
| Origin | https://github.com/ZenoxXYZ/IICT-Hoop.git |
| Java | Temurin 25.0.3+9 LTS |
| Maven | 3.10.2; found under D:\JAVA GAME PROJECT\Important packages |
| Git | 2.53.0.windows.2 |
| git status / git diff | Executed; README.md and .gitignore modified; 12 new files untracked; nothing staged |
| git diff --check | Passed for tracked-file changes; no whitespace errors reported |
| POM XML parse | Passed; 36 lines; explanation table matches line count |
| CI static inspection | 23 lines; explanation table matches; runtime execution UNVERIFIED |
| Ignore-rule probes | target output (root/nested), .class files and .vscode settings correctly ignored |
| Java source inventory | Zero .java files |
| Main/HEAD/origin-main refs | All remain 09739f0ce3c9d4eb6ec8d92c0033994ff2482b44 |
| mvn clean verify | FAILED, exit 1: Maven Central hostname resolution failed while resolving maven-clean-plugin:3.5.0 |
| Compilation and unit tests | UNVERIFIED; build stopped at plugin resolution |
| Gameplay / integration / manual acceptance | UNVERIFIED; no implementation or tests exist |
| GitHub Actions execution | UNVERIFIED; no commit or push performed |

Maven was added to PATH for the verification process only. A writable local
artifact cache was selected through MAVEN_OPTS:
`-Dmaven.repo.local=C:\Users\Lenovo\Documents\Codex\2026-11-26\new-chat\work\maven-repository`.
No global PATH, JAVA_HOME, Maven settings or repository configuration was edited.
The launcher printed `Access is denied.` before Maven started; Maven itself then
ran, read the POM and reported the explicit dependency-resolution failure above.
Do not treat this as a compilation failure or a successful build.

## Open decisions and next commands

- Confirm teammate and submission-machine Java 21 compatibility.
- Assign actual student identities to Developer A and Developer B.
- Students fill and review plan.md; no game architecture is supplied here.
- Approve the infrastructure after review and obtain a real successful Maven run
  with network access, then record CI evidence when available.
- Confirm packaging/launch instructions later, after student implementation.

In PowerShell, review this exact working copy first:

```powershell
Set-Location 'C:\Users\Lenovo\Documents\Codex\2026-11-26\new-chat\IICT-Hoop'
git branch --show-current
git status
git diff
git ls-files --others --exclude-standard
mvn clean verify
```

`git diff` does not show untracked file contents. Open those files too, or inspect
the staged diff after explicitly choosing to stage. After successful verification
and explicit student approval, the recommended commands are:

```powershell
git add AGENTS.md problem.md plan.md execute.md review.md README.md pom.xml .gitignore .github/workflows/ci.yml src/main/java/.gitkeep src/main/resources/.gitkeep src/test/java/.gitkeep src/test/resources/.gitkeep docs/WS00-foundation.md
git diff --cached --check
git diff --cached
git commit -m "chore: establish WS00 governance and Maven build"
git push -u origin chore/ws00-project-setup
```

These commit/push commands are recommendations only and were not executed.
Review a PR into main before any student-approved merge.

## Primary configuration references

- https://maven.apache.org/plugins-archives/maven-compiler-plugin-3.14.1/examples/set-compiler-release.html
- https://docs.junit.org/5.13.4/user-guide/
- https://maven.apache.org/surefire-archives/surefire-3.5.4/maven-surefire-plugin/dependencies.html
- https://github.com/actions/checkout
- https://github.com/actions/setup-java
