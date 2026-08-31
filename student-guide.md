# From chatbot to agent: a guide to agentic coding

*A short guide: what agentic coding is, the free ways to run agents, and where it goes next.*

If AI agents that actually **write code, run your tests, commit, open pull requests and review them** (instead of a chatbot you copy paste from) sound interesting, this is for you. It walks through the tooling exploration behind the bootcamp exercise and shows the free options.

## Agentic coding vs just a chatbot
A chatbot answers in a chat window and you copy the code over by hand. An **agent acts on the repo**: it reads the files, edits them, runs `./gradlew test`, commits, opens a PR, reviews a diff.

> [!NOTE]
> **The loop that matters:** a bounded task → the agent acts on the repo → **you verify** its output → hand off to the next role → **you stay the final validator**.
> Agents can be *confidently wrong*, so nothing gets merged blindly. Learning to specify, orchestrate and validate is the real skill.

## The exploration, step by step
Getting to a free, reliable setup took some digging. An agent runs inside a **harness** (the terminal tool that drives the loop and calls a model), so the journey was really about finding a harness and a model that stay free and reliable. The honest path:

1. **Pi on a free model.** Pi is a small open source terminal harness. Ran on a free API model (Google's Gemini; DeepSeek's free access had mostly closed), it drives a single agent fine, but free tiers cap at roughly 5 to 15 requests per minute, and an agent makes many quick calls, so anything heavier gets throttled and dies on a `429 rate limit`.
2. **Pi's multi agent extension, still free.** Pi even has an extension for real multi agent delegation (a coder handing to a reviewer, and so on). A single delegation works, but on free models the full workflow still hit the rate limit. So the blocker was never orchestration, it was free model throughput.
3. **Pi on Copilot's models.** Once Copilot Student unlocked, pointing the same Pi at Copilot's base model removed the rate limit wall: the full workflow ran on **almost no credits** (Copilot Student comes with 200 AI credits a month, and the base model is the cheapest per token, so it barely dents them, more below). Downside: you still install Pi and juggle an API key.
4. **Native Copilot.** Assigning a GitHub issue to Copilot made it open a PR on its own, and Copilot reviewed PRs as a bot. Zero install, but it runs in the background (*assign and wait*) and costs about 19 credits per cycle.
5. **The GitHub Copilot CLI (the winner).** An official agentic agent in the terminal: **live, native, multi agent built in**, and a full coder → PR → reviewer run costs only **about twenty credits**. A bit more than the Pi plus base model route, because it runs on premium models, but you get a live official tool with nothing to install beyond the CLI and no API key to manage. You watch it work like a local tool, but it is official and integrated.

> [!TIP]
> **Which one to use.** For this exercise, go with the **Copilot CLI** (`npm i -g @github/copilot`, it reuses your Copilot login). Want to keep credit use to a minimum? Point **Pi at the base model** (step 3). Both keep you **live and in control**, watching each step and validating, which is the whole point.
> The native background agent (step 4) is worth knowing about, but it *hides* the work, so it is not the way to go here.

## Other free routes (worth knowing)
The path above is the one we took, not the whole map. Other free ways to run agents:

| Tool | What it is | The catch |
| --- | --- | --- |
| **Antigravity CLI** (Google) | Free tier, all models with rate limits | Successor to the now closed free Gemini CLI |
| **Codex CLI** (OpenAI) | Runs on the ChatGPT free tier | Free tier limits apply |
| **Aider, Cline, OpenCode, Goose** | Open source, bring your own key | Free only on a free model, so the same rate limit wall as step 1 |

This space moves fast, so treat any single tool as a snapshot.

## Going further: the leading paid agents (for the project)
The free student setup is plenty for this exercise, but if you get deeper into agentic coding for the project, here are the tools most professional developers use in 2026 (prices change often, treat them as ballpark):

| Tool | What it is / best for | Pricing (2026, ballpark) |
| --- | --- | --- |
| **Claude Code** (Anthropic) | The most capable autonomous agent right now (leads the SWE bench benchmark, ~80.8% on real multi-file tasks). Terminal native, like the Copilot CLI. Uses far fewer tokens per task. | In every paid Claude plan: **Pro $20/mo**, **Max $100/mo** (5x, unlocks Opus), **Max $200/mo** (20x) |
| **Cursor** | The most popular AI coding tool (1M+ users). AI-first IDE, best for editing right inside the editor. | **Free**, **Pro $20/mo**, **Pro+ $60/mo** (background agents), **Ultra $200/mo** |
| **GitHub Copilot** (paid) | The one you already have free as a student. Widest editor support, deep GitHub integration. | **Pro $10/mo**, **Pro+ $39/mo** (more credits, strongest models) |
| **Others** | OpenAI's Codex (now in ChatGPT Plus/Pro), Windsurf, Devin, Replit Agent | varies |

What the paid tiers buy you: the **strongest models** (Claude Opus, GPT-5), **much higher limits** (no rate limit walls), **background and parallel agents**, and heavier autonomous runs on big codebases.

## Good to know
> [!IMPORTANT]
> * **Credits.** Copilot Student gives you **unlimited code completions** plus **200 GitHub AI credits a month** (1 credit = $0.01) for chat, the CLI and agents, which reset on the 1st. Billing is per token now, so the base model is the cheapest option and premium models (Claude, GPT-5) burn credits far faster.
> * **Self review.** You cannot formally *approve* your own PR on a single account (GitHub blocks self review), so a real approval needs the Copilot review bot or a teammate.

## What this teaches
1. **Specify a bounded task.** Agents shine on a clear, small scope and struggle with vague "build my app".
2. **Put durable rules in a file** (like an `AGENTS.md`) instead of explaining everything again in chat.
3. **Verify every output.** Rerun the tests, read the diff. The agent might be wrong.
4. **Orchestrate the roles and stay the final validator.** That is the mindset to reuse on a real project.

## Going further
* **GitHub Copilot CLI** docs: https://github.com/github/copilot-cli
* **Anthropic, Claude Code best practices** (context as infrastructure, research → plan → execute → review → ship): https://www.anthropic.com/engineering/claude-code-best-practices
* **The complete agentic playbook** (bounded tasks, clean context, ruthless verification): https://medium.com/@adnanmasood/agentic-software-development-the-complete-playbook-bounded-tasks-clean-context-and-ruthless-4d8c4cf9ab37
* **"Professional developers don't vibe, they control"** (arXiv): https://arxiv.org/pdf/2512.14012
* **Pi**, open source terminal harness: https://pi.dev
* **Compare the paid coding agents** (pricing and features): https://daily.dev/blog/ai-coding-tools-cost-cursor-vs-copilot-vs-claude-code-pricing/
