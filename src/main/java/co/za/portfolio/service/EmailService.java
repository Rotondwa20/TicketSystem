
package co.za.portfolio.service;

import co.za.portfolio.domain.Ticket;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromAddress;

    // SEND THE FIRST EMAIL WHEN THE TICKET IS CREATED
    // Returns the original Message-ID.
    public String sendTicketCreatedEmail(Ticket ticket) {

        String messageId = generateMessageId();

        String subject = "TicketFlow Support - Ticket #"
                + ticket.getTicketReference();

        String body =
                "Dear " + ticket.getCustomer().getName() + ",\n\n" +
                        "Your support ticket has been successfully created.\n\n" +
                        "Ticket Reference: " + ticket.getTicketReference() + "\n" +
                        "Title: " + ticket.getTicketTitle() + "\n" +
                        "Description: " + ticket.getTicketDescription() + "\n" +
                        "Status: " + ticket.getTicketStatus() + "\n" +
                        "Priority: " + ticket.getTicketPriority() + "\n\n" +
                        "We will notify you by email whenever there is an update " +
                        "to your ticket.\n\n" +
                        "Kind regards,\nTicketFlow Support";

        sendEmail(
                ticket.getCustomer().getEmail(),
                subject,
                body,
                messageId,
                null,
                null
        );

        return messageId;
    }

    // SEND AN UPDATE AS A REPLY TO THE EXISTING EMAIL THREAD
    // Returns the new Message-ID for the next update.
    public String sendTicketUpdateEmail(
            Ticket ticket,
            String originalMessageId,
            String previousMessageId) {

        String newMessageId = generateMessageId();

        String subject = "TicketFlow Support - Ticket #"
                + ticket.getTicketReference();

        String body =
                "Dear " + ticket.getCustomer().getName() + ",\n\n" +
                        "There has been an update to your support ticket.\n\n" +
                        "Ticket Reference: " + ticket.getTicketReference() + "\n" +
                        "Title: " + ticket.getTicketTitle() + "\n" +
                        "Current Status: " + ticket.getTicketStatus() + "\n" +
                        "Priority: " + ticket.getTicketPriority() + "\n\n" +
                        "Latest Description:\n" +
                        ticket.getTicketDescription() + "\n\n" +
                        "Thank you for your patience.\n\n" +
                        "Kind regards,\nTicketFlow Support";

        sendEmail(
                ticket.getCustomer().getEmail(),
                subject,
                body,
                newMessageId,
                previousMessageId,
                originalMessageId
        );

        return newMessageId;
    }

    // COMMON EMAIL SENDING METHOD
    private void sendEmail(
            String recipient,
            String subject,
            String body,
            String messageId,
            String inReplyTo,
            String originalMessageId) {

        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, false, "UTF-8");

            helper.setFrom(fromAddress);
            helper.setTo(recipient);
            helper.setSubject(subject);
            helper.setText(body, false);

            // Give this email a unique ID.
            message.setHeader("Message-ID", messageId);

            // Link update emails to the existing conversation.
            if (inReplyTo != null) {
                message.setHeader("In-Reply-To", inReplyTo);
            }

            if (originalMessageId != null) {
                String references = originalMessageId;

                if (inReplyTo != null &&
                        !inReplyTo.equals(originalMessageId)) {
                    references += " " + inReplyTo;
                }

                message.setHeader("References", references);
            }

            mailSender.send(message);

        } catch (MessagingException e) {
            throw new RuntimeException(
                    "Unable to prepare ticket email", e
            );
        }
    }

    // GENERATE A UNIQUE EMAIL MESSAGE ID
    private String generateMessageId() {
        String domain = fromAddress.substring(
                fromAddress.lastIndexOf("@") + 1
        );

        return "<" + UUID.randomUUID() + "@" + domain + ">";
    }
}
