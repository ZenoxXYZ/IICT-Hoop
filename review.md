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
| Java 21 submission runtime confirmed | TBD | UNVERIFIED |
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
