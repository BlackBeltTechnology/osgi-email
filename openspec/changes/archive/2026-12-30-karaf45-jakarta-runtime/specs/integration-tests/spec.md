## MODIFIED Requirements

### Requirement: Pax Exam container SHALL provision all required services

The Karaf 4.5.1 container SHALL be configured to have all OSGi services available for injection. The Spring 5.3 features SHALL come from `spring-legacy` 4.4.8 without its `<repository>` entries, so that no Karaf 4.4 or Jetty 9 features are added to the container.

#### Scenario: Service injection
- **GIVEN** the Pax Exam container is started with the `osgi-email` feature
- **WHEN** the test class is instantiated
- **THEN** `EmailService`, `SimpleMessageListener`, `BundleContext`, and `LogService` SHALL all be injectable via `@Inject`

#### Scenario: Spring 5.3 on Karaf 4.5
- **GIVEN** the Pax Exam container runs Karaf 4.5.1
- **WHEN** the `osgi-email` feature is installed
- **THEN** the Spring bundles SHALL have a version in the `[5.3,5.4)` range
- **AND** no Jetty 9 bundle SHALL be installed
