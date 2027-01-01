# AGENTS.md — `osgi-email-api/src/main/java/hu/blackbelt/email/api`

Public API of the OSGi email service.

| File | Purpose |
| --- | --- |
| `EmailService.java` | Interface `EmailService` with two `sendMessage` overloads: `EmailMessage<M>` and its builder. Nested Lombok `@Builder` `EmailMessage` (`emailBuilder`, `@Singular` collections) has a field `plaintTemplate`, which is misspelled. Nested `BinaryAttachment` has both `inputStream` and `bytes`; nothing in this file says which one is used. |
