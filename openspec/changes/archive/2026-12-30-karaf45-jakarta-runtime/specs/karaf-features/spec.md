## MODIFIED Requirements

### Requirement: Feature SHALL declare all required bundle dependencies

The `osgi-email` feature SHALL include all bundles necessary for the email service to function without requiring manual bundle installation. Because `handlebars` imports `javax.servlet`, which Karaf 4.5 no longer provides, the feature SHALL include `javax.servlet-api` as a dependency bundle.

#### Scenario: Install feature in Karaf
- **GIVEN** a Karaf 4.5.1 container with standard features and a `spring [5.3,5.4)` feature available
- **WHEN** `feature:install osgi-email` is executed
- **THEN** the following bundles SHALL be installed and started: `handlebars`, `osgi-email-api`, `osgi-email-impl`, `javax.mail-api`, `emailaddress-rfc2822`, `throwing-function`

#### Scenario: Servlet API for Handlebars
- **GIVEN** a Karaf 4.5.1 container in which no other bundle exports `javax.servlet`
- **WHEN** the `osgi-email` feature is resolved
- **THEN** `javax.servlet-api` SHALL be installed and `handlebars` SHALL resolve

### Requirement: Feature SHALL depend on prerequisite features

The `osgi-email` feature SHALL declare dependencies on `http`, `spring [5.3,5.4)`, `guava-33`, `subethamail`, and `scr` features. Karaf 4.5 only has Spring 6 features, so the `spring [5.3,5.4)` feature SHALL come from a repository that the container adds.

#### Scenario: Feature resolution
- **GIVEN** a Karaf 4.5.1 container with a feature repository that provides `spring` in the `[5.3,5.4)` range
- **WHEN** the `osgi-email` feature is resolved
- **THEN** the `scr` feature SHALL be installed as a dependency
- **AND** a Spring framework version in the `[5.3,5.4)` range SHALL be available
