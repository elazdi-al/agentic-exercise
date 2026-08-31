# Agent rules

Durable rules for any agent working in this exercise. Read this before acting.

## Task

Implement `conflicts` and `isFree` in `src/main/kotlin/com/github/se/bootcamp/agentic/TodoService.kt`.
The full spec is in `README.md`. Do not modify the tests.

## Definition of done

- `./gradlew test` is green (all tests in `TodoServiceTest.kt` pass).
- The code follows the delivery standards in `README.md` (style, commit format, PR sections).

## How to work

- Make one bounded change for this task only. Do not touch unrelated files.
- Stage only the files you changed (`git add <path>`); never `git add .` or `git add -A`, it can pull in local config like `local.properties`.
- Run `./gradlew test` and iterate until it passes. Read the failing tests carefully:
  they pin the exact boundary semantics.
- Share the overlap logic between `conflicts` and `isFree`; do not duplicate it.
- Commit with a short imperative subject (max 50 chars); keep the AI co-author trailer (SwEnt attributes AI-assisted commits).
- Keep the diff small and reviewable.
