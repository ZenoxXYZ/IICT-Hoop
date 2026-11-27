# Student-authored technical design

Status: UNFILLED. No game architecture has been selected by this document.
Students: complete and jointly review these sections before dependent work.

## Class responsibilities

| Student-proposed class | Responsibility | Owner | Reviewer | Decision status |
| --- | --- | --- | --- | --- |
| TBD | TBD | TBD | TBD | UNDECIDED |

## Relationships

| Student-proposed relationship | Reason | Lifetime/ownership | Alternatives considered |
| --- | --- | --- | --- |
| TBD | TBD | TBD | TBD |

## Interface contracts

| Student-proposed contract | Inputs/outputs | Preconditions/errors | Owner | Consumer agreement |
| --- | --- | --- | --- | --- |
| TBD | TBD | TBD | TBD | UNDECIDED |

## OOP evidence

| Principle | Student-designed evidence | Rationale | File/reference | Review status |
| --- | --- | --- | --- | --- |
| Encapsulation | TBD | TBD | TBD | UNVERIFIED |
| Abstraction/interfaces | TBD | TBD | TBD | UNVERIFIED |
| Inheritance | TBD | TBD | TBD | UNVERIFIED |
| Polymorphism | TBD | TBD | TBD | UNVERIFIED |

## Technical decisions

| Question/decision | Student proposal | Reason/alternatives | Both students approve | Date |
| --- | --- | --- | --- | --- |
| Teammate compatibility with Java release 25 | TBD | TBD | PENDING | TBD |
| Final framework alignment | FXGL 25 with transitive JavaFX 25.0.1; compiler release 25 | Official stable release baseline matches installed JDK; Maven artifact checked before POM edit; replaces earlier FXGL 21.1 choice | Alignment requested; both-machine validation PENDING | 28 November 2026 |
| Local/CI JDK alignment | Temurin 25 for local tools and CI | JDK 25.0.3 repository build and official release-25 sample passed; CI configured for 25 | Teammate, submission runtime and matching CI execution PENDING | 28 November 2026 |
| Launch and packaging | Wait for student-authored entry point | External official sample uses javafx-maven-plugin 0.0.8; game launch configuration, modules and distribution choice remain open | PENDING | TBD |
| All game design decisions | TBD | TBD | PENDING | TBD |

## Integration boundaries

| Boundary | Student-agreed data/behavior contract | Producer/consumer owners | Integration evidence |
| --- | --- | --- | --- |
| TBD | TBD | TBD | UNVERIFIED |

## Open questions and review

- Student questions: TBD.
- Review participants/date: TBD.
- Accepted design revision: TBD.
- Dependencies authorized to proceed: TBD.

## Revised responsibility allocation

- Developer A: WS01-A in-game graphical environment, assets, hoop visualization
  and fixed perspective; WS02 shooting input, power, ball behavior and animation;
  WS07 gameplay visual refinement.
- Developer B: WS01-B application window, interface, menus and layouts;
  WS03 mode selection, durations, countdown, session lifecycle and navigation;
  WS04 basket detection and scoring; WS07 HUD, menus and result refinement.
- Shared: WS05 single-player integration; WS06 simultaneous offline multiplayer;
  coordinated WS07 refinement; WS08 testing, debugging and OOP audit;
  WS09 documentation, packaging and submission.
- A/B identities and all game architecture/contracts remain student-owned.

## Shared student design checkpoint

Before parallel implementation, both students author and jointly approve the
relevant class responsibilities, relationships and contracts in the existing
tables. Record the participants, date and accepted revision above. These design
placeholders are intentionally unfilled; no architecture or signatures are supplied.

Categories to discuss include visual placement and assets; input and ball-state
information; session lifecycle/timing; basket outcomes and score presentation;
navigation/results; and multiplayer coordination. These are discussion categories,
not game-specific interface contracts.

Contract agreement is a start prerequisite, not a requirement to finish another
developer's implementation first. After WS00 and the relevant agreements,
WS01-A, WS01-B, WS02, WS03 and WS04 may begin in parallel. Acceptance against
actual interacting implementations comes later, as execute.md distinguishes.
WS05 must pass with evidence before WS06 implementation begins.

The earlier FXGL 21.1 / release-21 choice and verification are historical;
review.md preserves those results separately from final Java 25 / FXGL 25 checks.
Open compatibility questions: teammate JDK 25, actual FXGL 25 resolution in
Linux CI, submission OS/runtime and packaging, and future Maven handling of
upstream metadata warnings. Gluon Attach requests JavaFX graphics 20.0.2, but
Maven selects 25.0.1 throughout; no explicit JavaFX overrides are added.
