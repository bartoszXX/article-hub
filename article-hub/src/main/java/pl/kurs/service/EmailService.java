package pl.kurs.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender javaMailSender;

    public void sendEmail(String email, String category) {
        log.info("sendEmail({})", email);
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("Congratulations!");
            message.setText("You've won a balloon voucher for being the top " + category + " contributor of the day!");

            javaMailSender.send(message);
        } catch (MailException e) {
            log.error("Failed to send email: {}", e.getMessage());
        }
    }
}
