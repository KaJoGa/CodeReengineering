package birthdaygreetings;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

// Fix: Divergent Change
// Extracted the JavaMail and SMTP network logic into a dedicated EmailService class.
// Now, if we decide to change the way we send emails (e.g. using an API instead of JavaMail),
// we only need to change this class, not the core BirthdayService.
public class EmailService {
    private final String smtpHost;
    private final int smtpPort;

    public EmailService(String smtpHost, int smtpPort) {
        this.smtpHost = smtpHost;
        this.smtpPort = smtpPort;
    }

    public void sendMessage(String sender, String subject, String body, String recipient)
            throws AddressException, MessagingException {
        // Create a mail session
        java.util.Properties props = new java.util.Properties();
        props.put("mail.smtp.host", smtpHost);
        props.put("mail.smtp.port", "" + smtpPort);
        Session session = Session.getDefaultInstance(props, null);

        // Construct the message
        Message msg = new MimeMessage(session);
        msg.setFrom(new InternetAddress(sender));
        msg.setRecipient(Message.RecipientType.TO, new InternetAddress(recipient));
        msg.setSubject(subject);
        msg.setText(body);

        // Send the message
        send(msg);
    }

    // made protected for testing :-(
    protected void send(Message msg) throws MessagingException {
        Transport.send(msg);
    }
}
