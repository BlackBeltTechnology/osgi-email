# AGENTS.md — `osgi-email-impl-jakarta/src/test/java/hu/blackbelt/email/impl`

Jakarta-variant tests of the email service implementation. Runs against a real in-process SMTP server, with no `javax.mail` on the class path.

| File | Purpose |
| --- | --- |
| `EmailServiceImplTest.java` | Tests `plainText`, `htmlWithPictureAndAttachment` and `wrongPasswordAndWrongAddress` against a GreenMail server on port 0, user `shop`. Checks subject encoding, CC and BCC, reply-to, inline `cid` parts and attachments. Expects `MailAuthenticationException` for a wrong password and `IllegalArgumentException` for an invalid address. |
