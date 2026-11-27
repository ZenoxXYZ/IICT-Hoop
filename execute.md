# Provisional workstreams

Developer A/B identities remain TBD. Ownership is planned, not evidence of
implementation. Students own game architecture and contracts in plan.md.

Both students must complete and jointly approve the relevant shared design
checkpoint before parallel implementation. Contract agreement is distinct from
completed implementation: start prerequisites allow individual work; integration
dependencies identify the actual work needed for acceptance.

| WS | Scope | Owner | Start prerequisites | Integration / acceptance dependencies | Acceptance criteria | Status |
| --- | --- | --- | --- | --- | --- | --- |
| WS00 | Repository and environment | Shared | None | Both machines and CI | Governance and Maven foundation; evidence in review.md | MERGED via PR #1; historical CI PASS; teammate UNVERIFIED |
| WS01-A | In-game graphical environment | Developer A | WS00; relevant shared design/visual/asset agreements | Coordinate WS01-B and WS02 | IICT interior/assets/hoop visualization; fixed first-person low-angle 2.5D view; stationary camera/hoop; student review | UNVERIFIED |
| WS01-B | Application interface | Developer B | WS00; relevant shared design/window/navigation agreements | Coordinate WS01-A and WS03 | Application window, menus and layouts reviewed and integrated | UNVERIFIED |
| WS02 | Shooting and ball behavior | Developer A | WS00; relevant shared design/input/state/outcome agreements | WS01-A visuals; WS03 lifecycle; WS04 outcomes | Keyboard hold/release, power, timing, ball behavior and animation demonstrated | UNVERIFIED |
| WS03 | Round and session management | Developer B | WS00; relevant shared design/lifecycle/navigation/display agreements | WS01-B navigation; WS02/WS04 coordination | Mode selection, 30/60/90/120-second durations, countdown, session lifecycle, restart/menu navigation | UNVERIFIED |
| WS04 | Basket detection and scoring | Developer B | WS00; relevant shared design/ball/outcome/scoring agreements with A | WS02 actual ball behavior; WS03 lifecycle | Ten points per successful basket; misses and duplicate scoring checked | UNVERIFIED |
| WS05 | Single-player integration | Shared | WS01-A, WS01-B, WS02, WS03, WS04 ready for integration | All constituent work accepted together | Complete round through final result, restart and menu; recorded evidence | UNVERIFIED |
| WS06 | Offline multiplayer | Shared | WS05 gate PASSED; student multiplayer design/contract agreement | Accepted single-player behavior and coordinated inputs/scores/results | Simultaneous offline two-player round; independent scores; winner/tie; contingency only by recorded decision | UNVERIFIED |
| WS07 | Coordinated visual refinement | Shared: A gameplay visuals; B HUD/menus/results | Relevant visual agreements; WS05 for coordinated acceptance | Coordinate with WS06 | A refines gameplay visuals; B refines HUD/countdown, menus and results; consistent setting; no acceptance regressions | UNVERIFIED |
| WS08 | Testing, debugging and OOP audit | Shared | Checks throughout; WS05 for initial consolidated audit | WS06/WS07 for final audit | Actual test results, bug records, OOP evidence and contribution audit in review.md | UNVERIFIED |
| WS09 | Documentation, packaging and submission | Shared | WS08; final release review | Student entry point, agreed target OS/runtime and actual package | Accurate build/run instructions; tested runnable packaging; submission by 3 December 2026 | UNVERIFIED |

## First major delivery gate: single-player

WS05 must pass with recorded evidence before starting WS06 implementation.
Compilation alone never satisfies this gate. Record defects and decisions in
review.md and plan.md. Testing and review occur throughout; WS08 consolidates
evidence rather than postponing checks until the end.

## Working agreement

- Both students author and approve relevant responsibilities, relationships and
  contracts at the shared checkpoint in plan.md before splitting implementation.
- An agreed contract does not mean its producer is finished. For example, WS04
  can begin after agreement with A; acceptance against real ball behavior needs WS02.
- Use separate task branches and feature-specific commits authored by students.
- Keep changes focused and have the other developer review integration boundaries.
- Run Maven verification before proposing integration into main.
- Record actual contributor, files, reviews and check evidence; never invent progress.
- No AI-authored gameplay. No AI commit/push without explicit student approval.

## Transition infrastructure status

The lost transition was reconstructed on 28 November 2026. Historical results
from 27 November and new recovery checks are separated in review.md. No gameplay
workstream is complete because a build or external framework sample passes.
Final alignment uses Java release 25, FXGL 25 and transitive JavaFX 25.0.1.
The JDK 25.0.3 build and official release-25 UI sample compilation, visible output
and normal shutdown passed; these do not complete gameplay acceptance.
FXGL 25 Linux CI, teammate validation, submission runtime,
student design/contracts, review timing and any multiplayer fallback remain PENDING.
