# Your first coding agent

*A short, ungraded B3 exercise. You already code-reviewed a human PR earlier in B3; here you see how AI agents can write the code, open the pull request and review it, while you stay in charge.*

An **agent** is different from a chatbot: instead of answering in a chat window for you to copy from, it **acts on the repo** (reads files, edits them, runs the tests, commits, opens a PR, reviews a diff). You run three roles on one small task and orchestrate them, staying the final validator.

## What you will do
One bounded task, three roles:

1. a **coder** agent implements the task until the tests pass,
2. a **PR author** agent opens the pull request,
3. a **reviewer** agent reviews it.

You launch each role, check its output, and decide what happens next. Nothing gets merged blindly.

## Setup (free, a few minutes)
You need the **GitHub Student Developer Pack** (free), which gives you Copilot with 200 AI credits a month. A full run of this exercise costs about twenty of them (more if you iterate a lot).

Prerequisites: Git, the **GitHub CLI** (`gh`) signed in with `gh auth login` (so the agent can push the branch and open the PR without permission errors), a JDK (17+), and Node.js (for the CLI).

> [!NOTE]
> The exercise is a folder in your **own bootcamp repo** (the per-student repo you already use), so everything stays in one place. You work inside `agentic-exercise/`. Because it is your own repo, you are both the **author** and the **reviewer** of the pull request.

Open the exercise and check the starting point:

```
cd agentic-exercise
./gradlew test
```

The tests should **fail**: the task is not implemented yet. That failing suite is your target.

Create a branch for your work first, so you never let the agent commit on `main`:

```
git switch -c agentic-exercise
```

Install and start the agent, from the same `agentic-exercise/` folder:

```
npm install -g @github/copilot
copilot
```

`copilot` asks you to trust the folder and reuses your Copilot login. When the agent wants to run a command or edit a file, it asks for permission (Yes / Yes for the session / No). Press `Esc` to stop or exit.

## The task
Todos now carry a scheduled time range `[start, end)`. Implement two functions on `TodoService` in `src/main/kotlin/com/github/se/bootcamp/agentic/TodoService.kt`:

- `conflicts(todos)` returns every pair of todos whose ranges **overlap**.
- `isFree(todos, start, end)` returns whether a proposed range overlaps nothing.

The boundary rules are what make this real, read them carefully:
- Overlap uses **half-open** ranges `[start, end)`: back-to-back todos (`aEnd == bStart`) do **not** conflict.
- `ARCHIVED` todos never conflict.
- Zero-length todos (`start == end`) never conflict.
- Each conflicting pair appears once as `(earlier, later)` by start (ties by id); the list is sorted by `first.start`, then `first.id`, then `second.id`.

The exact semantics are pinned by the acceptance tests in `TodoServiceTest.kt`, which are the target. **Do not modify the tests.** A first, plausible-looking implementation usually gets a boundary wrong (closed instead of half-open, zero-length, duplicate pairs), so expect to read the failures and steer the agent. That is the point.

## The rules the agents follow: `AGENTS.md`
Open `AGENTS.md`. It holds the **durable rules** for any agent in this exercise: what "done" means, run `./gradlew test`, keep the diff small, commit format, keep the AI co-author trailer. Putting rules in a file means you do not re-explain them in every prompt, and every role starts from the same expectations. This is one of the habits to take into the project.

## Delivery standards
This is what the reviewer checks and what "done" means beyond the tests:
- **Code style:** Kotlin official style, a KDoc on public functions, no unused imports or dead code.
- **Commits:** one logical change, an imperative subject of at most 50 characters, and keep the AI co-author trailer the tool adds (SwEnt attributes AI-assisted work).
- **Pull request:** a description with these five sections, in order: Context, What changed, Why, Potential bugs, Future improvements.

## The flow
The **first** role comes with an example prompt, to show you the shape. For the **next two**, you write the prompt yourself: phrasing the task for an agent is part of the skill. For each role: the goal, what the agent does, what **you** verify, and why it matters.

### 1. Coder
Example prompt (your model for the rest):

> Read `AGENTS.md` and the task in `TodoService.kt`, then implement `conflicts` and `isFree` so that `./gradlew test` passes. Keep the diff small and commit following `AGENTS.md`.

- **Agent:** edits `TodoService.kt`, runs the tests, commits on your branch.
- **You verify:** rerun `./gradlew test` yourself and read the diff. Green? Is the change small and sensible?
- **Why:** agents can be *confidently wrong*. You never trust output you have not checked.

### 2. PR author
**Your goal (write the prompt):** get the agent to push the branch and open a pull request into `main`, with a description that has these sections, in order: Context, What changed, Why, Potential bugs, Future improvements.

- **Agent:** pushes the branch and opens the PR (the CLI talks to GitHub directly).
- **You verify:** read the description. Do the sections match what actually changed, or is it padding?
- **Why:** the PR is how a reviewer understands the change. The agent drafts it; you make sure it is honest.

### 3. Reviewer
Start a **fresh session** (just run `copilot` again) so the reviewer does not simply defend the coder's work. A fresh session starts from a blank context: the agent does not remember the previous chat, it only sees the current state of the repo (the files and the Git history).

**Your goal (write the prompt):** get a reviewer agent to review the open PR against `AGENTS.md` and the delivery standards: the tests pass, the commit format, the PR sections, and whether `conflicts` and `isFree` share the overlap logic instead of duplicating it. It should leave a comment on anything that is off.

- **Agent:** posts comments on the PR.
- **You:** read them, keep what is valid, drop what is not, and have the final say.
- **Why:** separating author from reviewer catches what the author missed. You remain the validator.

> [!NOTE]
> On your own PR, GitHub only lets you leave **comments**, not a formal Approve or Request changes. For a real second-identity review you can request the **Copilot code review** bot on the PR, which reviews as a separate reviewer.

## What counts as done
This is **ungraded**. "Done" is:
- the acceptance tests pass, and
- the delivery follows the standards (Kotlin style, one clean commit, the five PR sections).

The exact code does not matter. What matters is steering the agents, through your prompts, so that what they produce respects the standards.

## Reflect
Worth a few minutes (and the kind of *why* the exam can ask):
- Where was the agent confidently wrong, and how did you catch it?
- What did you have to spell out to get a good result?
- What did `AGENTS.md` save you from repeating?
- Where would you still refuse to trust an agent without checking?

## Going further
For what agentic coding is and the other free ways to run agents, see the companion guide `student-guide.md`.
