# Shipyard Java Demo

A small merchant payout codebase intended to serve as Shipyard's public target repository. It is deliberately compact but has real fee and payout logic, a security-sensitive configuration helper, and JUnit tests across multiple files. This codebase is just a demo codebase to run the multiagent devops tool. Demo API used to exercise the Shipyard agent.

## Requirements

- Java 17 or newer
- Maven 3.9 or newer

## Run locally

```bash
mvn test
mvn checkstyle:check
```

GitHub Actions runs lint and tests as separate jobs. The workflow is `.github/workflows/ci.yml`.

## Shipyard setup

The Shipyard policy and label allowlist are in `.shipyard/`. Protected paths include the CI workflow, Shipyard policy, payment code and security code. The policy is intended to be read from `main` by Shipyard, not from a pull request's proposed version.

Create the labels listed in `.shipyard/labels.yml` in the GitHub repository before running Shipyard against it.

## Protected paths

- `.github/workflows/**`
- `.shipyard/**`
- `src/main/java/com/example/shipyard/payments/**`
- `src/main/java/com/example/shipyard/security/**`

## Example scenarios

Use separate branches and realistic PR descriptions when preparing Shipyard's checklist: a docs-only change for Tier 0, normal tested features for human approval, changes in protected code that must not merge, and deliberately failing CI/review cases. Never put real credentials in a test PR; use only clearly fake values.
