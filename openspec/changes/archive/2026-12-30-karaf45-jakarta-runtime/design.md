## Context

Part of feature: **karaf45-jakarta-runtime**

## Upstream Changes

## Upstream Module Changes

### karaf-features


**Files changed:** 20

- `AGENTS.md`

- `karaf-features-apache-arrow/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-common/pom.xml`

- `karaf-features-common/src/main/feature/feature.xml`

- `karaf-features-eclipse-emf/pom.xml`

- `karaf-features-google/pom.xml`

- `karaf-features-google/src/main/feature/feature.xml`

- `karaf-features-jackson/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-jasperreports/pom.xml`

- `karaf-features-jxls/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-xdocreport/pom.xml`

- `.../src/main/feature/feature.xml`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### mapper


**Files changed:** 10

- `AGENTS.md`

- `README.md`

- `.../blackbelt/mapper/itest/CoercerServiceTest.java`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/features/spec.md`

- `.../specs/mapper-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### openapi-generator-cxf-jaxrs-client-osgi-ds

**API Surface:**

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public class JakartaOutputTest`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static final TemporaryFolder OUTPUT = new TemporaryFolder()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static void generate()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedFilesDoNotUseOldApis()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedCodeUsesJakarta()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedPomTargetsCxf4()`


**Files changed:** 17

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/codegen/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../codegen/JavaCXFClientOsgiDsCodegen.java`

- `.../resources/JavaJaxRS/cxf/osgi/ds/api.mustache`

- `.../JavaJaxRS/cxf/osgi/ds/api_test.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/model.mustache`

- `.../cxf/osgi/ds/modelServiceActivator.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pojo.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pom.mustache`

- `.../hu/blackbelt/openapi/JakartaOutputTest.java`


### osgi-asciidoc-converter


**Files changed:** 8

- `AGENTS.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### osgi-configuration-mapper

**API Surface:**

- `src/test/java/hu/blackbelt/configuration/mapper/DefaultTemplatedConfigSetTest.java: public void init() throws IOException, InvalidSyntaxException, InterruptedException`


**Files changed:** 12

- `AGENTS.md`

- `CONTRIBUTING.md`

- `README.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/configuration-mapper/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `src/main/bindings/SkipElementProperties.xjc`

- `.../OsgiTemplatedConfigurationSetHandler.java`

- `.../mapper/DefaultTemplatedConfigSetTest.java`


### cxf-jaxrs-application-manager

**API Surface:**

- `src/main/java/hu/blackbelt/jaxrs/CxfServerManager.java: public void startApplication(final Long applicationId, final Application application, final Bundle registeringBundle, final List<Object> providers)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public class BundleDelegatingClassLoader extends ClassLoader`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public Bundle getBundle()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public void bundleChanged(BundleEvent event)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Object load(ClassLoader cl, Bus b)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Extension cloneNoObject()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public class CxfOsgiActivator implements BundleActivator`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void start(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void stop(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void removedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void modifiedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public HttpService addingService(ServiceReference<HttpService> reference)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: public void updated(Dictionary properties) throws ConfigurationException`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public class CxfServerManagerTest`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void setUp() throws Exception`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bus getBus()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void tearDown()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleThatRegisteredTheApplication()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleOfApplicationClassWhenServiceIsAlreadyUnregistered()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void keepsBundleOnRestart()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Map<String, Object> getProperties()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public String get()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bundle getBundle()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`


**Files changed:** 27

- `AGENTS.md`

- `CHANGELOG.md`

- `README.md`

- `examples/echo/Echo.java`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/application-management/spec.md`

- `.../specs/cxf-server/spec.md`

- `.../specs/providers/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../hu/blackbelt/jaxrs/ApplicationManager.java`

- `.../java/hu/blackbelt/jaxrs/ApplicationStore.java`

- `.../java/hu/blackbelt/jaxrs/CxfServerManager.java`

- `.../java/hu/blackbelt/jaxrs/ServerManager.java`

- `.../hu/blackbelt/jaxrs/SharedProviderStore.java`

- `.../jaxrs/application/BasicApplication.java`

- `.../jaxrs/osgi/BundleDelegatingClassLoader.java`



## Module: osgi-email

### Module Architecture (from AGENTS.md)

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

### Deployment Layer

| Module | Type | Purpose |
|--------|------|---------|
| `osgi-email-karaf-features/` | Karaf feature | Feature XML declaring the `osgi-email` feature with dependencies on `http`, `spring [5.3,5.4)`, `guava-33`, `subethamail`, `scr`, and all required bundle JARs. |

### Test Layer

| Module | Type | Purpose |
|--------|------|---------|
| `osgi-email-itest/` | jar | Pax Exam integration tests (`@RunWith(PaxExam.class)`) running inside a real Karaf 4.4.7 container. Tests email sending with templates, attachments, and inline content against the embedded SubEthaSMTP server on port 10025. Uses JUnit 4 (Pax Exam requirement). |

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
- **Karaf Maven Plugin** (4.4.7) — Feature verification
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
- **Versioning:** `${revision}` property (currently `1.0.1-SNAPSHOT`), managed by `flatten-maven-plugin`
- **Branch naming:** GitFlow — `feature/JNG-*`, `release/*`, `bugfix/JNG-*`, `support/JNG-*`, `hotfix/JNG-*`
- **Rule:** Every commit must reference a JIRA ticket (`JNG-xxx`)
- **CI:** GitHub Actions — build on push to `develop`, PRs to `develop`/`master`/`release/*`

## Important Notes

1. The `EmailMessage` uses a generic type parameter `<M>` for the template model — any object type can be used as a model, resolved via Handlebars' MapValueResolver, JavaBeanValueResolver, and FieldValueResolver.
2. `JavaMailSenderActivator` uses `ConfigurationPolicy.REQUIRE` — the service will not activate without OSGi configuration being provided.
3. The bundle plugin's Export-Package currently references `hu.blackbelt.epsilon.runtime.*` which appears to be a copy-paste artifact; the actual packages are `hu.blackbelt.email.api` and `hu.blackbelt.email.impl`.
4. Integration tests require the full Karaf container to be provisioned — they are significantly slower than unit tests.
5. The project uses `@SneakyThrows` from Lombok to handle checked exceptions in `sendMessage()`.
6. Template field is named `plaintTemplate` (not `plainTemplate`) — this is the established API name.

## Related Documentation

- [README.md](README.md) — Project overview with architecture diagrams
- [CONTRIBUTING.md](CONTRIBUTING.md) — Development setup and contribution guidelines
- [.github/CIFLOW.md](.github/CIFLOW.md) — CI/CD pipeline and branching strategy


## Design

## Context

The largest and riskiest step of the Java 25 work. It is done on Java 21, so that it can be released and used on its own.

## Goals / Non-Goals

**Goals:** the same application behaviour on Karaf 4.5, proven by the same tests.
**Non-Goals:** supporting `javax` and `jakarta` applications in one container.

## Decisions

**D1 One coordinated branch.** All modules move on one feature branch in rank order. Merging half of it would leave `develop` without a working platform. Pull requests merge upstream first, in one session.

**D2 Mechanical conversion first.** One commit per module contains only the scripted package change. Manual fixes follow in separate commits, so that reviewers can skip the first one. The script is `convert-jakarta.py`. Run on all 39 modules on 2026-12-30 it left two places for a manual change, and a second run changed nothing. It also removes the CXF features from `test-features.xml`: the tests of the model modules install them without need, and do not start on Karaf 4.5 with them.

**D3 Convert three APIs only.** `javax.ws.rs`, `javax.servlet` and `javax.xml.bind` become `jakarta`. The trial ran with everything else on `javax`: `annotation`, `inject`, `mail`, `json`, `validation`, `transaction`. OSGi `Import-Package` ranges, SCR descriptors, `feature.xml` files, templates (`*.hbs`) and string literals are converted too.

**D4 Old JAXB for libraries.** A library that needs `javax.xml.bind` gets it from the ServiceMix bundles, as in the trial. docx4j is the known open case (finding F13).

**D5 No maintenance of the old line.** Decided by Robert Csakany on 2026-12-30: no support for the old Karaf, so there are no maintenance branches. Published `javax` releases stay available, but get no fixes. Because of that, `develop` must stay releasable until all pull requests are ready: they are merged together, and the last release before the merge is named in the migration guide. The 18 modules whose published result changes get the next major version. The 20 script-only modules and `judo-meta-jsl` change only their tests and keep their version, because a new major version of a model would force everything that uses it to be rebuilt.

**D6 JNG-6488 step 3 comes first.** Guice 6 and Guava 33 change the same Karaf features. JNG-6488 is done.

**D7 One variant.** Only the Jakarta variant is published, no `javax` twin per release. `guice-cxf` and `guice-jetty` move to CXF 4 and Jetty 12 together with the rest, coordinated with `standalone-guice-runtime`, which is developed at the same time.

**D9 What the script alone is enough for.** Tried on JDK 21 with the published versions of the other modules: 20 modules build and pass their tests after the script. In 17 of them the log confirms Karaf 4.5.1. `judo-meta-query` and `mapper` pass, but keep no Karaf log. `judo-rdbms-schema` has no test in Karaf. `osgi-email`, `judo-tatami` and `judo-meta-jsl` need more, see their module tasks.

**D10 CXF features belong to `karaf-features`.** All other feature files for third-party libraries are there. The repository is `mvn:hu.blackbelt.karaf.features/apache-cxf-features/${karaf-features-version}/xml/features`; it replaces `mvn:org.apache.cxf.karaf/apache-cxf/...` and needs `jackson-features` next to it. The feature names stay the same, but only the ones JUDO uses exist.

**D8 Known start problem.** Starts of Northwind sometimes stall, also on Karaf 4.4 (JNG-6526). A stalled start is repeated and counted, not treated as a failure of this change.

## Risks / Trade-offs

- Spring stays on 5.3, which gets no free updates any more. Spring 6 needs Jakarta transactions, but Pax TransX is still `javax`.
- PostgreSQL, the reference projects, frontends and performance were not part of the trial.
- Missing `Import-Package` changes only show at runtime. Integration tests must start every feature, not only compile.
- 39 modules on one branch drift from `develop`. The branch should be short-lived.

## Batch run

JDK 21. Expect stops: this change is not mechanical everywhere.

