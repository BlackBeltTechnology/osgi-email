# OSGi Email Service - Project Documentation

## Project Overview


**Repository:** BlackBeltTechnology/osgi-email
**License:** Apache License 2.0
**Java Version:** 21 (Zulu JDK)
**Build System:** Maven 3.9+ with Maven Bundle Plugin for OSGi packaging

1. Provides an OSGi-based email service API (`EmailService`) with builder-pattern DTOs for constructing email messages with attachments and inline content.
2. Implements email sending via Spring Mail (`JavaMailSender`) with Handlebars template processing for both plain text and HTML bodies.
3. Supports full SMTP configuration through OSGi Config Admin, including authentication, TLS/SSL, proxy, and SASL settings.
4. Includes an embedded SubEthaSMTP test server (`LogSmtpServer`) for development and integration testing.
5. Deploys as Apache Karaf features with integration tests running in a real Karaf container via Pax Exam.

## Code Instructions

1. First think through the problem, read the codebase for relevant files.
2. Before you make any major changes, check in with me and I will verify the plan.
3. Please every step of the way just give me a high level explanation of what changes you made.
4. Make every task and code change you do as simple as possible. We want to avoid making any massive or complex changes. Every change should impact as little code as possible. Everything is about simplicity.
5. Maintain a documentation file that describes how the architecture of the app works inside and out.
6. Never speculate about code you have not opened. If the user references a specific file, you MUST read the file before answering. Make sure to investigate and read relevant files BEFORE answering questions about the codebase. Never make any claims about code before investigating unless you are certain of the correct answer - give grounded and hallucination-free answers.
7. For implementation use TDD (Test-Driven Development): write or update tests first to define the expected behaviour, verify they fail, then write the minimal implementation to make them pass.
8. Use DRY (Don't Repeat Yourself): extract reusable logic into separate classes, utilities, or components. If the same pattern appears in multiple places, refactor it into a shared helper.

## Directory Structure

```
osgi-email-parent/
├── osgi-email-api/              # Service interface and data models (bundle)
├── osgi-email-impl/             # Spring Mail + Handlebars implementation (bundle)
├── osgi-email-impl-jakarta/     # Same sources for Spring 6 and Jakarta Mail, without OSGi (jar)
├── osgi-email-karaf-features/   # Karaf feature XML descriptor (feature)
├── osgi-email-itest/            # Pax Exam integration tests (jar)
├── .github/                     # CI workflows and documentation
├── .mvn/                        # Maven wrapper and extensions
├── logback-test.xml             # Test logging configuration
└── pom.xml                      # Parent POM with shared config
```

## Core Modules

### API Layer

| Module | Type | Purpose |
|--------|------|---------|
| `osgi-email-api/` | OSGi bundle | Defines `EmailService` interface with `sendMessage()` methods, `EmailMessage<M>` builder DTO (from, tos, ccs, bccs, replyTo, subject, templates, model, attachments), and `BinaryAttachment` builder DTO. No external dependencies. |

### Implementation Layer

| Module | Type | Purpose |
|--------|------|---------|
| `osgi-email-impl/` | OSGi bundle | `EmailServiceImpl` — immediate DS component implementing `EmailService`. Uses Spring's `JavaMailSender` (injected via `@Reference`), Handlebars templating with Map/JavaBean/Field value resolvers, and RFC2822 email validation. Supports `SimpleMailMessage` for plain text and `MimeMessageHelper` for HTML/attachments. |
| `osgi-email-impl/` | OSGi bundle | `JavaMailSenderActivator` — config-required DS component that reads SMTP settings from OSGi Config Admin and registers a `JavaMailSender` service. Configured via `JavaMailSenderConfiguration` metatype (70+ SMTP properties). |
| `osgi-email-impl/` | OSGi bundle | `LogSmtpServer` — config-required DS component that starts an embedded SubEthaSMTP server and logs all received emails. Used for testing. |
| `osgi-email-impl-jakarta/` | jar | No sources of its own: build copies `osgi-email-impl/src/main/java` with `import javax.mail.` → `import jakarta.mail.`, without `LogSmtpServer`. Spring 6.2, Angus Mail. For `judo-platform-standalone`: `new EmailServiceImpl(JavaMailSender)`. Not for Karaf. `EmailServiceImplTest` sends to GreenMail. See change: JNG-6577. |

### Deployment Layer

| Module | Type | Purpose |
|--------|------|---------|
| `osgi-email-karaf-features/` | Karaf feature | Feature XML declaring the `osgi-email` feature with dependencies on `http`, `spring [5.3,5.4)`, `guava-33`, `subethamail`, `scr`, and all required bundle JARs. |

### Test Layer

| Module | Type | Purpose |
|--------|------|---------|
| `osgi-email-itest/` | jar | Pax Exam integration tests (`@RunWith(PaxExam.class)`) running inside a real Karaf 4.5.1 container. Tests email sending with templates, attachments, and inline content against the embedded SubEthaSMTP server on port 10025. Uses JUnit 4 (Pax Exam requirement). |

## Technology Stack

### Core Technologies
- **OSGi Declarative Services** (6.0) — Component model with `@Component`, `@Reference`, `@Activate`, `@Deactivate`
- **OSGi Metatype** — Configuration via `@ObjectClassDefinition`, `@Designate`, `@AttributeDefinition`
- **Spring Mail** (5.2.0) — `JavaMailSender`, `SimpleMailMessage`, `MimeMessageHelper`
- **Handlebars** (4.2.0) — Mustache-style template engine for email bodies
- **javax.mail** (1.6.2) — Java Mail API
- **SubEthaSMTP** (3.1.7) — Embedded SMTP server for testing
- **emailaddress-rfc2822** (2.2.0) — RFC2822-compliant email address validation
- **Lombok** (1.18.48) — `@Builder`, `@Slf4j`, `@Getter`, `@SneakyThrows` code generation
- **Guava** (30.0-jre) — Utility collections

### Build & Quality
- **Maven** 3.9+ with `./mvnw` wrapper
- **Maven Bundle Plugin** (6.0.0) — OSGi bundle packaging
- **Karaf Maven Plugin** (4.5.1) — Feature verification
- **Flatten Maven Plugin** (1.1.0) — CI-friendly `${revision}` versioning
- **JUnit 5** (5.6.2) — Unit testing (Jupiter)
- **JUnit 4** — Integration testing (Pax Exam requires it)
- **Pax Exam** (4.13.5) — OSGi container integration testing
- **Mockito** (5.25.0) — Mocking
- **Hamcrest** (2.1) — Assertions
- **JaCoCo** (0.8.16) — Code coverage
- **SonarQube** — Code quality analysis

## Build Commands

```bash
# Full build
mvn clean install

# Run all tests
mvn clean test

# Run integration tests only
mvn test -pl osgi-email-itest

# Run a specific test class
mvn test -pl osgi-email-itest -Dtest=EmailITest

# Skip submodules (parent only)
mvn clean install -DskipModules=true

# Using Maven wrapper
./mvnw clean install
```

### Maven Profiles

| Profile | Purpose |
|---------|---------|
| `modules` | Default — includes all four submodules (active unless `-DskipModules=true`) |
| `sign-artifacts` | GPG-sign artifacts using `sign-maven-plugin` |
| `release-judong` | Deploy snapshots to JUDO Nexus (`nexus.judo.technology`) |
| `release-central` | Deploy releases to Maven Central via Sonatype OSSRH |
| `generate-github-asciidoc-diagrams` | Generate HTML from AsciiDoc with PlantUML diagram support |
| `update-source-code-license` | Update Apache 2.0 license headers in all source files |

## Key Configuration Files

| File | Purpose |
|------|---------|
| `pom.xml` | Parent POM — shared dependencies, plugin management, profiles, `${revision}` versioning |
| `logback-test.xml` | Logback configuration for test execution |
| `.mvn/extensions.xml` | Maven extensions (wagon-file, wagon-webdav, buildtime, profile-activator) |
| `osgi-email-karaf-features/src/main/feature/feature.xml` | Karaf feature descriptor for the `osgi-email` feature |
| `osgi-email-itest/src/test/resources/test-features.xml` | Test-specific Karaf features for Pax Exam |

## Development Environment

**Required:**
- Java 21 JDK (Zulu recommended)
- Maven 3.9+ (or use `./mvnw`)

**IDE Settings:**
- `.vscode/settings.json` and `.zed/settings.json` are provided with Java format disabled, auto-import disabled, and Maven source download enabled

**OSGi Configuration for Testing:**
- `LogSmtpServer` listens on `localhost:10025`
- `JavaMailSenderActivator` configured with test SMTP credentials (`user`/`password`)

## Git Workflow

- **Main Branch:** `develop`
- **Versioning:** `${revision}` property (currently `2.0.0-SNAPSHOT`), managed by `flatten-maven-plugin`
- **Branch naming:** GitFlow — `feature/JNG-*`, `release/*`, `bugfix/JNG-*`, `support/JNG-*`, `hotfix/JNG-*`
- **Rule:** Every commit must reference a JIRA ticket (`JNG-xxx`)
- **CI:** GitHub Actions — build on push to `develop`, PRs to `develop`/`master`/`release/*`

## Important Notes

1. The `EmailMessage` uses a generic type parameter `<M>` for the template model — any object type can be used as a model, resolved via Handlebars' MapValueResolver, JavaBeanValueResolver, and FieldValueResolver.
2. `JavaMailSenderActivator` uses `ConfigurationPolicy.REQUIRE` — the service will not activate without OSGi configuration being provided.
3. The bundle plugin's Export-Package currently references `hu.blackbelt.epsilon.runtime.*` which appears to be a copy-paste artifact; the actual packages are `hu.blackbelt.email.api` and `hu.blackbelt.email.impl`.
4. Integration tests require the full Karaf container to be provisioned — they are significantly slower than unit tests.
5. The project uses `@SneakyThrows` from Lombok to handle checked exceptions in `sendMessage()`.
6. Karaf 4.5 has no `spring-legacy` features, only Spring 6. The build copies `spring-legacy` 4.4.8 without its `<repository>` lines to `target/spring-legacy/features.xml` (`maven-antrun-plugin` in the parent POM), because those lines bring Karaf 4.4 and Jetty 9. Containers that install `osgi-email` need a `spring [5.3,5.4)` feature from the same kind of file.
7. Template field is named `plaintTemplate` (not `plainTemplate`) — this is the established API name.

## Related Documentation

- [README.md](README.md) — Project overview with architecture diagrams
- [CONTRIBUTING.md](CONTRIBUTING.md) — Development setup and contribution guidelines
- [.github/CIFLOW.md](.github/CIFLOW.md) — CI/CD pipeline and branching strategy

<!-- dox-doctrine -->
## Documentation Update Protocol (WRITE discipline)

Per-directory `AGENTS.md` files form a tree. Each directory `AGENTS.md` is the
per-file record for the files in that directory. This module-root `AGENTS.md`
holds doctrine + architecture pointers only — never a per-file index.

**Keep the root lean.** This file loads into every agent turn — every byte costs
tokens on every turn. A verbose root file buries the rules the model must follow
(signal dilution) and measurably degrades adherence; a lean file keeps doctrine
salient. Default assumption: your update does NOT belong in the root — route it
by the table below.

**Route every doc update by kind:**

| Kind of update | Goes in |
|---|---|
| New file in a directory, or its per-file detail / change history | Nearest directory `AGENTS.md`. Add a `` | `<basename>` | <purpose> | `` row, path-alphabetical. |
| Data flow, protocol, architecture rationale | `docs/architecture.md` or a `docs/<topic>.md` |
| End-user / developer setup | `README.md` |
| Cross-cutting rule every agent needs every turn (rare) | this module-root `AGENTS.md` |

**Read before editing (chain walk).** Before editing a file, read the nearest
`AGENTS.md` chain root→leaf so you know the file's recorded purpose, contracts,
and change history. Do not edit blind.

**Update after editing (closeout pass).** After changing a file, update its row
in the nearest directory `AGENTS.md`: find the file's row, update its purpose in
place; if absent, add it in path-alphabetical order. New directory → scaffold
its `AGENTS.md`. One row per file. The purpose carries a one-line summary, key
exported symbols, contracts/invariants, and `See change: <id>` history.

**Row style (caveman).** Short declarative fragments. Drop articles. Subject →
verb → object, present tense. One fact per row. Prefer concrete tokens (paths,
symbols, env vars) over prose. Keep identifiers verbatim.

**Size rule — split an over-large directory `AGENTS.md` file-based.** pi
auto-injects a directory `AGENTS.md` on every turn when cwd sits at/below it, so
an over-large directory `AGENTS.md` is not supported. Split it file-based: a row
exceeding the length threshold promotes to a per-file `<File>.AGENTS.md`
sidecar carrying that file's full detail (including every `See change:`). The
sidecar is pull-only — its name is not `AGENTS.md`, so pi never auto-injects it
— yet it stays search-indexed (`agents` doc_type). The directory `AGENTS.md`
keeps a one-line summary plus a `→ see `<File>.AGENTS.md`` pointer. Rows within
the threshold stay verbatim (lossless).

## Finding docs (READ discipline)

`kb_*` tools are faster and cheaper than raw search — they return a one-line
purpose + key exports per file, not raw bytes. **This fires on the ACTION, not
the intent** — before you `grep`/`rg` for a symbol, `cat`/read a file to learn
what it does, or chase an import, the kb call goes first. It fires **even
mid-task when you already know the file**; knowing the file does not exempt you.
When your reflex is the left column, run the right column instead:

| You're about to… | Do this FIRST instead |
|---|---|
| `grep -rn "SymbolName" src/` — find where a fn / type / const lives | `kb_search --doc-type agents "SymbolName"` — tree indexes key exports per file |
| `grep -rn "feature\|topic" src/` — how does X work / where's X handled | `kb_search "feature topic"` |
| `cat` / read a file just to learn its purpose before editing | `kb agents <path>` — one-line purpose + exports + change history |
| chase imports / callers across files | `kb_neighbors <path\|heading>` |
| read one doc section in full | `kb_get <path> <section>` |

**Fall-through (explicit):** if the kb call returns nothing relevant, `rg` /
source read is allowed — then add the missing directory `AGENTS.md` row per the
WRITE discipline. kb does NOT replace grep; it goes first.

<!-- dox-check -->
## Pull request check for `AGENTS.md` rows

Which files need a row: files in a directory that has an `AGENTS.md`. Files in the repository root need none, and files
in an existing directory without an `AGENTS.md` need none until it gets one; never add them to this file. A new source
directory gets its own `AGENTS.md`. Without the `kb_*` tools, search with `rg` and read the files directly.

`.github/workflows/dox.yml` reports on a pull request: a changed file whose row was not updated, a deleted file that still
has a row, and in `src/` also a new file without a row, a new directory without an `AGENTS.md`, and a new row that
names a missing file. It does not ask for changes to `pom.xml` rows. With `--mode warn` in the workflow it only reports, with `--mode fail` it fails the pull request.
Run it before you push: `python3 .github/scripts/check-dox.py --base origin/develop` (`origin/master` in a repository
without `develop`).

Rows still right after the change? End a commit message with an empty line and then this line:
`Dox-Unchanged: <reason>`
It counts for every unchanged row of the pull request, so read them all first.
