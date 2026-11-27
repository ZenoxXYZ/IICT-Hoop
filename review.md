# Verification and review records

Use PASS or FAIL only after execution, with evidence. Unexecuted checks remain
UNVERIFIED. Record date, student/checker, environment, and exact commit or working
tree revision. A build with no sources/tests proves initial configuration only.

## Compilation verification template

| Date/checker | Revision/environment | Command | Exit/result | Evidence | Status |
| --- | --- | --- | --- | --- | --- |
| TBD | TBD | mvn clean verify | Not executed | TBD | UNVERIFIED |

## Unit test template

| ID | Requirement / student-authored test | Expected | Actual / test count | Evidence | Status |
| --- | --- | --- | --- | --- | --- |
| TBD | TBD | TBD | Not executed | TBD | UNVERIFIED |

Do not record zero discovered tests as unit tests passing. Surefire normally
discovers names such as *Test.java and *Tests.java. Confirm test discovery and
counts once students add tests. No test implementations are supplied in WS00.

## Manual acceptance test template

| ID | Requirement | Setup/action | Expected | Actual/evidence | Status |
| --- | --- | --- | --- | --- | --- |
| MAN-01 | Setting and perspective | TBD by students | IICT interior; low-angle 2.5D; fixed first-person camera/hoop | Not executed | UNVERIFIED |
| MAN-02 | Shooting | TBD by students | Keyboard hold/release, power and timing observable | Not executed | UNVERIFIED |
| MAN-03 | Scoring | TBD by students | Ten points per successful basket | Not executed | UNVERIFIED |
| MAN-04 | Durations and display | Repeat for 30/60/90/120 seconds | Visible score/countdown and correct round duration | Not executed | UNVERIFIED |
| MAN-05 | Single-player gate | Complete round; restart; return to menu | Final result and working navigation | Not executed | UNVERIFIED |
| MAN-06 | Simultaneous offline multiplayer | Two players; winning and tie outcomes | Independent scores; correct winner/tie | Not executed | UNVERIFIED |
| MAN-07 | Contingency, only if approved | Record decision before checking sequential mode | Matches explicitly revised scope | Not executed | UNVERIFIED |

## Integration test template

| ID | Agreed boundary/contract | Revision/setup | Expected | Actual/evidence | Status |
| --- | --- | --- | --- | --- | --- |
| TBD | Student contract reference in plan.md | TBD | TBD | Not executed | UNVERIFIED |

Automated integration-test execution is not configured in WS00. Record manual
integration checks explicitly; any later automated setup needs a separate review.

## Pull request review template

- PR / branch / revision: TBD.
- Author and reviewer: TBD.
- Scope, requirement and student authorship: TBD.
- Correctness, Java style, OOP rationale and boundary compatibility: TBD.
- Commands executed, results, test counts, manual evidence: UNVERIFIED.
- Risks and requested corrections: TBD.
- Review decision: UNVERIFIED.
- Commit/push/merge approval, if any: NOT GIVEN.

## Bug record template

| ID/severity | Reporter/revision | Reproduction and expected behavior | Actual behavior | Cause/fix explanation | Retest evidence | Status |
| --- | --- | --- | --- | --- | --- | --- |
| TBD | TBD | TBD | TBD | TBD | Not executed | UNVERIFIED |

AI bug assistance must cite existing code, explain corrections line by line,
and remain focused on the specific observed defect.

## Individual contribution evidence template

| Student | Actual contribution | Files | Commit/PR | Review evidence | Understanding/viva evidence | Status |
| --- | --- | --- | --- | --- | --- | --- |
| Developer A (identity TBD) | TBD | TBD | No evidence recorded | TBD | TBD | UNVERIFIED |
| Developer B (identity TBD) | TBD | TBD | No evidence recorded | TBD | TBD | UNVERIFIED |

Record AI-assisted infrastructure separately; never represent it as independently
student-authored gameplay or invent commits to populate this table.

## OOP evidence matrix

| Requirement | Student code location | Explanation and justification | Reviewer/evidence | Status |
| --- | --- | --- | --- | --- |
| Encapsulation | TBD | TBD | TBD | UNVERIFIED |
| Abstraction/interfaces | TBD | TBD | TBD | UNVERIFIED |
| Inheritance | TBD | TBD | TBD | UNVERIFIED |
| Polymorphism | TBD | TBD | TBD | UNVERIFIED |
| Meaningful classes | TBD | TBD | TBD | UNVERIFIED |
| Java style / folder structure | TBD | TBD | TBD | UNVERIFIED |

## Final release verification template

| Check | Evidence | Status |
| --- | --- | --- |
| Clean checkout builds on both students' machines | TBD | UNVERIFIED |
| Java 25 submission runtime confirmed | TBD | UNVERIFIED |
| Tests discovered, executed and counted | TBD | UNVERIFIED |
| Single-player gate passed | TBD | UNVERIFIED |
| All approved requirements accepted; scope changes recorded | TBD | UNVERIFIED |
| Multiplayer winner and tie checked | TBD | UNVERIFIED |
| Open defects assessed by both students | TBD | UNVERIFIED |
| OOP, style, contributions and viva readiness reviewed | TBD | UNVERIFIED |
| CI passed for exact release revision | TBD | UNVERIFIED |
| Actual runnable packaging and launch instructions checked | TBD | UNVERIFIED |
| Assets and attribution reviewed | TBD | UNVERIFIED |
| Submission files and 3 December 2026 deadline confirmed | TBD | UNVERIFIED |

## WS00 execution record

26 November 2026 (Asia/Dhaka), AI-assisted infrastructure check, uncommitted
working tree based on 09739f0, branch chore/ws00-project-setup:

| Check | Actual result | Status |
| --- | --- | --- |
| mvn clean verify, Maven 3.10.2 / Temurin 25.0.3 | Exit 1; repo.maven.apache.org hostname could not resolve; maven-clean-plugin:3.5.0 could not be downloaded | FAIL (environment/plugin resolution) |
| Compilation | Not reached | UNVERIFIED |
| Unit tests | Not reached; no test files exist | UNVERIFIED |
| Manual/gameplay/integration tests | Not executed; no game implementation exists | UNVERIFIED |
| GitHub Actions | Not executed | UNVERIFIED |

See docs/WS00-foundation.md for exact location, environment and handoff notes.

## Historical WS00 follow-up (record recovered from 27 November session)

The initial DNS/plugin resolution failure above is preserved. Subsequent results
do not change that attempt's result. The following historical evidence was
inspected in the prior conversation, not re-executed as WS00 work during recovery.

| Historical check | Evidence/result | Status |
| --- | --- | --- |
| Later local WS00 build | PR #1 author and merge message report local build PASSED; original successful console log was not supplied | REPORTED PASS; not independently replayed at WS00 revision |
| PR #1 merge | GitHub metadata inspected 27 November: merged=true; head a484c57d8109ff40519752cdace9cfde6229d153; merge 289795c4950e586aeb3386aee6a2b4d8e2d788db; merged 26 November 2026 04:17:07 Asia/Dhaka | HISTORICALLY VERIFIED MERGED |
| WS00 PR CI | Maven verification run 45711523169; head a484c57d8109ff40519752cdace9cfde6229d153; completed/success | HISTORICAL PASS |
| WS00 main CI | Maven verification run 45711903499; head 289795c4950e586aeb3386aee6a2b4d8e2d788db; verify job 139548167104 and Temurin 21 / Verify Maven project steps inspected | HISTORICAL PASS |
| Teammate review/environment | No evidence inspected | UNVERIFIED |

References: [PR #1](https://github.com/ZenoxXYZ/IICT-Hoop/pull/1),
[PR CI](https://github.com/ZenoxXYZ/IICT-Hoop/actions/runs/45711523169),
[main CI](https://github.com/ZenoxXYZ/IICT-Hoop/actions/runs/45711903499).
WS00 CI predates FXGL; it proves no FXGL runtime or gameplay acceptance.

## Historical FXGL transition — 27 November 2026 (Asia/Dhaka)

Recovered from the previous conversation's actual tool results. These are
historical checks, not new verification on the restored checkout. Revision was
the uncommitted chore/fxgl-stack-transition working tree based on 289795c.

| Historical check | Actual result from prior session | Status |
| --- | --- | --- |
| Environment | Windows 11 amd64; Temurin 25.0.3+9; Maven 3.10.2 at the former installation | HISTORICALLY VERIFIED |
| Dependency tree | Exit 0; FXGL modules 21.1, JavaFX 21.0.1 including win artifacts; no mixed JavaFX versions; JUnit 5.13.4 retained | HISTORICAL PASS |
| Repository clean verify | Exit 0 at 17:47:42; no Java sources or tests; placeholder-only JAR | HISTORICAL PASS, infrastructure only |
| Debug dependency tree | Exit 0; six duplicate profile IDs in upstream org.openjfx:javafx:21.0.1 explained nonfatal warnings | HISTORICAL PASS with warnings |
| External official UISample | One upstream source compiled at release 21; observed Untitled 0.0 window and Hello World text; Close clicked; javafx:run exited 0 | HISTORICAL PASS, limited sample only |
| Runtime warnings | Native-access System.load and deprecated Unsafe.allocateMemory warnings | HISTORICALLY OBSERVED |
| Git diff validation | diff --check exited 0; nothing staged/committed/pushed/merged | HISTORICAL PASS |
| JDK 21, teammate, transition Linux CI and game checks | Not executed | UNVERIFIED |

The earlier uncommitted transition files were lost with the local checkout.
Recovery below reconstructs those six files in the restored permanent workspace.

## Historical recovery verification — 28 November 2026 (Asia/Dhaka)

Checker: AI-assisted infrastructure session. Working tree: chore/fxgl-stack-transition
based on 289795c4950e586aeb3386aee6a2b4d8e2d788db.
Permanent location: `D:\JAVA GAME PROJECT\IICT-Hoop`. Initial tree was clean;
HEAD, main and the locally restored origin/main ref matched 289795c. Remote
origin is https://github.com/ZenoxXYZ/IICT-Hoop.git. No other checkout was created.

All recovery Maven commands use this new executable:
`D:\JAVA GAME PROJECT\Important packages\apache-maven-3.10.2-bin\apache-maven-3.10.2\bin\mvn.cmd`.
The obsolete installation is not used. Initial sandbox `-version` printed an
Access is denied message; rerunning with approved tool escalation returned the
version and ran resolution successfully.

| New check | Actual result | Status |
| --- | --- | --- |
| java -version | Temurin 25.0.3+9; JAVA_HOME points to C:\Program Files\Eclipse Adoptium\jdk-25.0.3.9-hotspot | VERIFIED |
| Maven -version | Maven 3.10.2 at new installation; runtime JDK 25.0.3; Windows 11 amd64 | VERIFIED |
| JDK 21 search | Not found in inspected Program Files Adoptium/Java or user .jdks locations; not an exhaustive disk search; no JDK installed by recovery | JDK 21 execution UNVERIFIED |
| Source inspection | Only four src .gitkeep files; no Java sources or tests | VERIFIED |
| Maven -B dependency:tree | Exit 0 at 00:48:15; FXGL modules 21.1; JavaFX base/graphics/controls/fxml/media 21.0.1 plus win artifacts; JUnit Jupiter 5.13.4; no mixed JavaFX versions | PASS |
| Dependency metadata warnings | Six upstream OpenJFX model warnings; Gluon .meta/prefixes.txt had no available checksum for integrity validation; dependency resolution still succeeded | OBSERVED, nonfatal |
| Maven -B clean verify | Exit 0 at 00:50:27; no source/tests compiled or executed; placeholder-only JAR produced | PASS, infrastructure only |
| Maven -B -X dependency:tree | Exit 0; duplicate profile IDs confirmed for linux-x86_64, linux-aarch64, macosx-x86_64, macosx-aarch64, windows-x86_64 and windows-x86 in org.openjfx:javafx:21.0.1 | PASS with upstream warnings |
| External official sample clean compile | Reused surviving external temporary sample; clean compile rebuilt one source with release 21 on JDK 25.0.3; exit 0 at 00:48:44 | PASS |
| External sample actual rendering | Newly observed Untitled 0.0 window and visible Hello World text via Computer Use; engine logged FXGL 21.1 / JavaFX 21.0.1 / Java 25.0.3 on Windows | PASS, limited sample only |
| External sample shutdown | Close clicked; javafx:run returned BUILD SUCCESS / exit 0 at 00:49:08 | PASS |
| New sample runtime warnings | System.load native-access warning in javafx.graphics and renderer Unsafe.allocateMemory deprecation warning; no critical error observed | OBSERVED; JDK 21 retest pending |
| Local JDK 21 execution, teammate and submission runtime | Not executed/confirmed | UNVERIFIED |
| FXGL Linux CI | Existing ubuntu-latest / Temurin 21 workflow preserved; no matching recovery run because no commit/push made | UNVERIFIED |
| Unit, gameplay, manual acceptance and integration checks | No game/test sources; no game checks executed | UNVERIFIED |

The external sample is upstream educational code, not student-authored gameplay.
Its source, POM and launch commands remain outside this checkout; see
[docs/FXGL-transition.md](docs/FXGL-transition.md). No game architecture, game
entry point or graphical game implementation was generated. JDK 25 sample
success was limited evidence; the baseline at that recovery was JDK 21.
The final Java 25 / FXGL 25 alignment below supersedes that configuration.

Recovery diff review: `git status` and `git diff` inspected; `git diff --check`
exited 0. POM XML parsing succeeded. Only pom.xml, README.md, plan.md, execute.md,
review.md and new docs/FXGL-transition.md are changed. AGENTS.md, problem.md,
the CI workflow and all src files are unchanged. Nothing is staged, committed,
pushed or merged. Recommended commit/push commands are instructions in the
transition guide, not executed actions or contribution evidence.

## Final Java 25 / stable FXGL 25 alignment — 28 November 2026 (Asia/Dhaka)

Checker: AI-assisted infrastructure session. Branch chore/fxgl-stack-transition,
working tree based on e63fc8d (the committed FXGL transition). Prior inspection
found six unstaged changes: .github/workflows/ci.yml, README.md,
docs/FXGL-transition.md, execute.md, pom.xml and review.md. All diffs were read;
a temporary patch snapshot was saved outside the checkout before further edits.
The intentional compiler release 25, Temurin 25 CI, Java 25 release checklist,
current Maven path and supporting documentation changes were preserved.

This section records newly executed alignment checks. All preceding WS00,
FXGL 21.1 and release-21 sample results remain historical. Current configuration
is Temurin 25, compiler release 25, FXGL 25 and transitive JavaFX 25.0.1.

| New alignment check | Actual result | Status |
| --- | --- | --- |
| Official release and artifact, before POM edit | Official release 25 identifies Java 25 / JavaFX 25.0.1 baseline. Maven Central FXGL 25 POM returned HTTP 200, artifact fxgl with parent com.github.almasb:fxgl-framework:25; parent properties source.version=25, jfx.version=25.0.1 | VERIFIED |
| java -version / Maven -version | Temurin 25.0.3+9; Maven 3.10.2 at D:\JAVA GAME PROJECT\Important packages\apache-maven-3.10.2-bin\apache-maven-3.10.2, runtime JDK 25.0.3; Windows 11 amd64. Escalated Maven version execution succeeded after initial sandbox Access is denied message | VERIFIED |
| Maven -B dependency:tree | Exit 0 at 04:42:10; FXGL modules 25; all selected JavaFX base/graphics/controls/fxml/media artifacts 25.0.1 including win classifiers; Kotlin 2.3.0, Gluon Attach 4.0.24, Jackson 2.19.4; JUnit Jupiter 5.13.4 retained | PASS |
| Verbose filtered JavaFX tree | Exit 0 at 04:42:45; Gluon Attach audio/storage/util/lifecycle request javafx-graphics:20.0.2 at runtime, omitted for conflict with 25.0.1. No mixed versions in selected JavaFX dependencies | PASS, mediated older requests |
| Debug dependency tree | Exit 0; six duplicate-profile warnings traced through Gluon Attach to omitted org.openjfx:javafx:20.0.2 metadata; profiles linux-x86_64, linux-aarch64, macosx-x86_64, macosx-aarch64, windows-x86_64 and windows-x86 | PASS with nonfatal upstream warnings |
| Maven -B clean verify | Exit 0 / BUILD SUCCESS at 04:42:20; compiler 3.14.1 and Surefire 3.5.4 unchanged. No Java/test sources; placeholder-only JAR produced | PASS, infrastructure only |
| Official tag-25 external sample clean compile | Fresh download of upstream UISample.java and LICENSE to a separate disposable temporary folder; one source compiled with release 25; exit 0 at 04:42:24 | PASS |
| Actual FXGL 25 graphical output | Computer Use observed Untitled 0.0 window with Hello World text; engine logged FXGL 25 / JavaFX 25.0.1 / Java 25.0.3 on Windows | PASS, limited official sample |
| Sample normal shutdown | Window Close clicked; javafx:run returned BUILD SUCCESS / exit 0 at 04:43:04 | PASS |
| Runtime warnings | System.load native-access warning from javafx.graphics; no critical error or Unsafe warning observed in this run. Older FXGL 21.1 runtime warnings remain historical | OBSERVED |
| Existing intentional CI edit | Temurin 25 setup and java-version '25' preserved; ubuntu-latest, Maven verify command, triggers and permissions retained | CONFIGURATION INSPECTED |
| Exact Java 25 / FXGL 25 GitHub Actions run | Not executed for this uncommitted alignment | UNVERIFIED |
| Teammate, submission runtime/package, game behavior and tests | No evidence supplied; game/test sources remain absent | UNVERIFIED |

References: [FXGL repository](https://github.com/AlmasB/FXGL),
[stable release 25](https://github.com/AlmasB/FXGL/releases/tag/25),
[Maven Central FXGL 25 POM](https://repo.maven.apache.org/maven2/com/github/almasb/fxgl/25/fxgl-25.pom),
[published parent POM](https://repo.maven.apache.org/maven2/com/github/almasb/fxgl-framework/25/fxgl-framework-25.pom).

The sample is unchanged official educational code outside the game checkout:
`C:\Users\Lenovo\AppData\Local\Temp\fxgl-25-official-ui-c54f30413be440819d8c09fe9f26c59b`.
Its own POM uses FXGL 25, release 25, compiler 3.14.1 and
javafx-maven-plugin 0.0.8 with the actual upstream basics.UISample entry point.
No game entry point, explicit JavaFX dependency, override or exclusion was added
to IICT Hoop. Balanced workstreams, student design placeholders, the shared design
checkpoint, single-player gate, approved requirements and academic restrictions
are preserved. No second repository copy or gameplay implementation was created.

Final diff review: `git diff --check` exited 0; seven files are modified relative
to e63fc8d (the original six plus plan.md), all unstaged. The CI diff still
contains exactly the pre-existing Temurin 21-to-25 name/version change.
AGENTS.md, problem.md and all src files have no diff. No commit, push or merge
was performed during this alignment.
