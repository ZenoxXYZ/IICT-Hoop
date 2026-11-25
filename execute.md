# Provisional workstreams

All dependencies below are planning dependencies, not a game architecture.
Students must author and agree the relevant contracts in plan.md before
parallel work. Developer A/B identities remain TBD. Status here records no
verified gameplay implementation.

| WS | Scope | Owner | Depends on | Acceptance criteria | Implementation status |
| --- | --- | --- | --- | --- | --- |
| WS00 | Repository and environment | Shared | None | Governance reviewed; Maven verification on both machines; CI run recorded | UNVERIFIED; foundation prepared locally only |
| WS01 | Graphical interface | Developer B | WS00; student design agreement | IICT interior, fixed first-person low-angle 2.5D view, stationary hoop/camera; student review | UNVERIFIED |
| WS02 | Shooting and ball behavior | Developer A | WS00; student design agreement | Keyboard hold/release with power and timing demonstrated | UNVERIFIED |
| WS03 | Round configuration and session | Developer B | WS00; student design agreement; WS01 integration | All four durations selectable; visible countdown; restart/menu behavior reviewed | UNVERIFIED |
| WS04 | Basket detection and scoring | Developer A | WS02; student contract agreement | Successful baskets award ten points; missed attempts and duplicate scoring checked | UNVERIFIED |
| WS05 | Single-player integration | Shared | WS01, WS02, WS03, WS04 | Complete single-player round through final result, restart, and menu; evidence recorded | UNVERIFIED |
| WS06 | Offline multiplayer | Shared | WS05 gate passed; student multiplayer design agreement | Simultaneous offline two-player round; independent scores; winner/tie; contingency only by recorded decision | UNVERIFIED |
| WS07 | Visual refinement | Developer B; Developer A review | WS05; coordinate with WS06 | Readable score/countdown/results and consistent setting; no acceptance regressions | UNVERIFIED |
| WS08 | Testing and quality audit | Shared | WS05 for initial audit; WS06/WS07 for final audit | Actual test results, bug records, OOP evidence, and contribution audit in review.md | UNVERIFIED |
| WS09 | Documentation and submission | Shared | WS08; final release review | Accurate README, build/run instructions, release checklist and submission by 3 December 2026 | UNVERIFIED |

## First major delivery gate: single-player

WS05 must pass with recorded evidence before starting WS06 implementation.
Compilation alone never satisfies this gate. Keep defects and decisions visible
in review.md and plan.md. Testing and review occur during every workstream;
WS08 consolidates evidence rather than postponing checks until the end.

## Working agreement

- Agree shared contracts together before splitting implementation.
- Use separate task branches and feature-specific commits authored by students.
- Keep changes focused; ask the other developer to review integration boundaries.
- Run Maven verification before proposing integration into main.
- Record actual contributor, files, review, and check evidence.
- Do not fabricate progress or mark a workstream complete without evidence.
- No AI-authored gameplay. No AI commit/push without explicit student approval.

## Decisions still required

Developer A/B mapping; Java 21 compatibility on teammate and submission machine;
student-authored architecture/contracts; timing of reviews; multiplayer fallback
decision if needed. All remain PENDING.
