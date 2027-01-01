# AGENTS.md — `osgi-email-itest/src/test/java/hu/blackbelt/email`

Pax Exam integration test for the email bundle in Karaf. Starts the `osgi-email` feature with config for the SMTP sink and the mail sender.

| File | Purpose |
| --- | --- |
| `EmailITest.java` | Pax Exam test `test` sends one message with a text attachment and inline content through `EmailService`, then asserts `Assert.assertTrue(true)`, which checks nothing. Rule `thrown` and the injected `bundleContext` and `messageListener` are never used. |
| `KarafFeatureProvider.java` | Pax Exam helper: `karafConfig(Class)`, `configureVmOptions`, `getFreePort`, `getOsgiService`, `waitWebPage`. Near-identical to the encryption ITest's copy, which lacks the endorsed library path. Class javadoc says "RDBMS filestore", a copy-paste from the filestore module. |
