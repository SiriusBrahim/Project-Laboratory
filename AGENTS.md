# AGENTS.md — Shared Repository and Agent Boundaries

This repository is the planning, documentation, and coordination hub for projects. It is not the source-code monorepo for every listed product.

## Global rules
- Never overwrite or delete user decisions, constraints, project details, or prior review evidence.
- Never commit directly to `main`; use the automation's designated persistent branch and existing PR.
- Before writing, inspect the latest `main` and the automation branch/PR. Preserve unmerged PR-only reports and state files when refreshing a branch from `main`.
- Never merge or close a PR unless the user explicitly asks.
- Separate verified facts, user-approved decisions, assumptions, and AI recommendations.
- Do not claim tests, builds, device runs, or external research were performed unless they actually were.

## Repository boundary — critical
- `Project-Laboratory` is a planning/documentation repository. It does not automatically authorize changes to separate application repositories.
- The coding automation may create or modify code only for a genuinely new project explicitly approved for implementation **inside this repository**, and only under a clearly designated path such as `apps/<project-slug>/` or `src/<project-slug>/` after the user approves that location and its architecture.
- Do not create a generic `src/` or `apps/` tree, scaffold a project, or add implementation code merely because a plan exists.
- Existing products whose source code lives in another GitHub repository (including Cinethos, CineTrack, and Pixelfang) are out of scope. Do not clone, edit, open PRs against, or otherwise modify those repositories from this automation.
- Work in a separate repository requires an explicit user request naming that repository and authorizing the specific implementation task. The Project-Laboratory plan alone is not authorization.
- If no project meets these conditions, do not code. Report the blocker and request the missing authorization/decision.

## Project review rules
- Application and software project folders live only under `projeler/uygulamalar/<slug>/`; literary work folders live only under `projeler/yazarlik/<slug>/`.
- Gemini Project Review discovers only direct `projeler/uygulamalar/*/README.md` files. Gemini Writing Review discovers only direct `projeler/yazarlik/*/README.md` files.
- Folder location is the authoritative classifier. Do not use the literary inventory to decide whether a folder is an application or a literary work. Folders under `arsiv/kapsam-disi/` are never discovered.
- For applications, inspect available source code and tests when actually present and accessible; distinguish static review from executed verification. For concept-only projects, assess architecture, requirements, feasibility, dependencies, risks, roadmap, and acceptance criteria without describing absent source code as a code defect.
- Literary works are excluded from application review and coding. They are handled only by the writing workflow.
- Keep project-specific reports and review state separate. Avoid broad repeated scans; prioritize changed commits, unfinished work, critical blockers, and oldest review dates.

## Writing workflow ownership
- Gemini owns `raporlar/yazarlik/durum/gemini.md`, its own literary reports, and its own review-state JSON.
- ChatGPT owns `raporlar/yazarlik/durum/chatgpt.md` and its own reports.
- Each agent may read the other's status file but must never edit it.
- ChatGPT signals a handoff by incrementing the work-specific handoff ID in its own file. Gemini records the consumed ID in its own JSON state; Gemini must not clear or edit ChatGPT's handoff.
- Never edit literary source text or project README files without explicit user authorization.
