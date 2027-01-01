package hu.blackbelt.email.impl;

import com.icegreen.greenmail.util.GreenMail;
import com.icegreen.greenmail.util.ServerSetup;
import hu.blackbelt.email.api.EmailService.EmailMessage;
import jakarta.mail.BodyPart;
import jakarta.mail.Message;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mail.MailAuthenticationException;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import static hu.blackbelt.email.api.EmailService.BinaryAttachment.binaryAttachmentBuilder;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Sends to a real SMTP server, without javax.mail on the class path. */
class EmailServiceImplTest {

    private final GreenMail server = new GreenMail(new ServerSetup(0, "localhost", ServerSetup.PROTOCOL_SMTP));

    @BeforeEach
    void start() {
        server.start();
        server.setUser("shop@test.hu", "shop", "secret");
    }

    @AfterEach
    void stop() {
        server.stop();
    }

    @Test
    void plainText() throws Exception {
        service("secret").sendMessage(EmailMessage.emailBuilder().from("shop@test.hu").to("a@test.hu").cc("b@test.hu").bcc("c@test.hu")
                .replyTo("reply@test.hu").subject("Őszi ár").plaintTemplate("Kedves {{name}}!").model(Map.of("name", "Ödön")));

        assertEquals(3, server.getReceivedMessages().length, "one for each recipient");
        final MimeMessage message = server.getReceivedMessages()[0];
        assertEquals("Őszi ár", message.getSubject());
        assertEquals("Kedves Ödön!", message.getContent().toString().trim());
        assertEquals("reply@test.hu", message.getReplyTo()[0].toString());
        assertEquals(1, message.getRecipients(Message.RecipientType.CC).length);
        assertEquals(null, message.getRecipients(Message.RecipientType.BCC));
    }

    @Test
    void htmlWithPictureAndAttachment() throws Exception {
        service("secret").sendMessage(EmailMessage.emailBuilder().from("shop@test.hu").to("a@test.hu").subject("Map")
                .htmlTemplate("<b>{{name}}</b><img src='cid:map'>").plaintTemplate("{{name}}").model(Map.of("name", "Őri & Társa"))
                .inputStreamInlinedContent("map", binaryAttachmentBuilder().inputStream(new ByteArrayInputStream(new byte[]{1, 2})).mimeType("image/png").build())
                .inputStreamAttachment("számla.pdf", binaryAttachmentBuilder().inputStream(new ByteArrayInputStream(new byte[]{3, 4, 5})).mimeType("application/pdf").build()));

        final List<BodyPart> parts = new ArrayList<>();
        collect((MimeMultipart) server.getReceivedMessages()[0].getContent(), parts);
        assertEquals(List.of("text/plain", "text/html", "image/png", "application/pdf"), parts.stream().map(EmailServiceImplTest::type).toList());
        assertEquals("<b>Őri &amp; Társa</b><img src='cid:map'>", parts.get(1).getContent());
        assertEquals("<map>", parts.get(2).getHeader("Content-ID")[0]);
        assertArrayEquals(new byte[]{3, 4, 5}, parts.get(3).getInputStream().readAllBytes());
        assertTrue(jakarta.mail.internet.MimeUtility.decodeText(parts.get(3).getFileName()).equals("számla.pdf"), parts.get(3).getFileName());
    }

    @Test
    void wrongPasswordAndWrongAddress() {
        final EmailMessage.EmailMessageBuilder<Object> message = EmailMessage.emailBuilder().from("shop@test.hu").to("a@test.hu").plaintTemplate("a").model(Map.of());
        assertThrows(MailAuthenticationException.class, () -> service("other").sendMessage(message));
        assertEquals("Email is not valid: nobody", assertThrows(IllegalArgumentException.class, () -> service("secret").sendMessage(message.to("nobody"))).getMessage());
        assertEquals(0, server.getReceivedMessages().length);
    }

    private EmailServiceImpl service(final String password) {
        return new EmailServiceImpl(new JavaMailSenderActivator().getJavaMailSender(new Hashtable<>(Map.of("mail.smtp.host", "localhost",
                "mail.smtp.port", server.getSmtp().getPort(), "mail.smtp.user", "shop", "mail.smtp.password", password, "mail.smtp.auth", "true"))));
    }

    private static void collect(final MimeMultipart multipart, final List<BodyPart> parts) throws Exception {
        for (int i = 0; i < multipart.getCount(); i++) {
            if (multipart.getBodyPart(i).getContent() instanceof MimeMultipart inner) {
                collect(inner, parts);
            } else {
                parts.add(multipart.getBodyPart(i));
            }
        }
    }

    private static String type(final BodyPart part) {
        try {
            return part.getContentType().replaceAll(";(?s).*", "").toLowerCase(java.util.Locale.ROOT);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
