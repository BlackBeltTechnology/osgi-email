# AGENTS.md — `osgi-email-impl/src/main/java/hu/blackbelt/email/impl`

OSGi implementation of the email API. `EmailServiceImpl` sends through a `JavaMailSender` that `JavaMailSenderActivator` registers. `LogSmtpServer` is an SMTP sink that logs what it receives.

| File | Purpose |
| --- | --- |
| `EmailServiceImpl.java` | Implements `EmailService`. `sendMessage(EmailMessage)` sends plain text, HTML or MIME multipart with attachments through `emailSender`. Renders Handlebars templates on each call. `listToArray` rejects invalid addresses with `IllegalArgumentException`. Swaps the thread context class loader during send. Throws `RuntimeException` when neither HTML nor plain template is set. |
| `JavaMailSenderActivator.java` | OSGi component that registers a `JavaMailSender` built by `getJavaMailSender(Dictionary)`. Copies `mail.smtp.host`, `mail.smtp.user`, `mail.smtp.password`, `mail.smtp.port` and every other `mail.` key. `activate` ignores its `JavaMailSenderConfiguration` parameter and reads `componentContext.getProperties()`. |
| `JavaMailSenderConfiguration.java` | Metatype annotation with 56 `mail.smtp.*` attributes. `mail.smtp.password` is typed `AttributeType.STRING`, not a password type. `mail.smtp.socks.port` is a STRING while `mail.smtp.port` is INTEGER. |
| `LogSmtpServer.java` | OSGi component running an `SMTPServer` on `logSmtpServerPort` (default 10025). `logSmtpServerHost` (default localhost) only goes to `setHostName`, no bind address is set, so it listens on all interfaces. `accept` returns true for any sender and recipient. `deliver` logs the full message body at INFO level. |
