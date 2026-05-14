package util;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class EmailUtility {

    public static void sendEmail(String toEmail, String subject, String messageText) throws IOException {

        
        Properties fileProps = new Properties();

        InputStream input =
        EmailUtility.class
        .getClassLoader()
        .getResourceAsStream("util/email.properties");

        fileProps.load(input);

        final String fromEmail =
        fileProps.getProperty("email");

        final String password =
        fileProps.getProperty("password");

        Properties props = new Properties();

        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        props.put("mail.smtp.connectiontimeout", "10000");

        props.put("mail.smtp.timeout", "10000");

        props.put("mail.smtp.writetimeout", "10000");

        Session session = Session.getInstance(props,
            new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(fromEmail, password);
                }
            });
      //  session.setDebug(true);

        try {
            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(toEmail)
            );

            message.setSubject(subject);
            message.setContent(messageText, "text/html");

            Transport.send(message);

            System.out.println("Email Sent Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}