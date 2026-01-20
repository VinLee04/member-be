package com.demo.app.service;

import com.demo.app.entity.User;
import com.demo.app.exception.AppException;
import com.demo.app.exception.ErrorCode;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class EmailService {

    final JavaMailSender javaMailSender;
    @NonFinal
    @Value("${spring.mail.username}")
    String fromEmail;

    @Async
    public void sendEmail(String verifyCode, String subject, String content, User user) {
        // Lấy ra email chuẩn bị gửi
        String toAddress = user.getEmail();

        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);

        try {
            helper.setFrom(fromEmail, "Vin Lee");
            helper.setTo(toAddress);
            helper.setSubject(subject);

            content = content.replace("[[name]]", user.getUsername());
            content = content.replace("[[VERIFY_CODE]]", verifyCode);

            helper.setText(content, true);

            javaMailSender.send(message);
        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new AppException(ErrorCode.INVALID_KEY);
        }
    }

//    private void sendResetPasswordEmailWithPreparator(String email, String code) {
//        MimeMessagePreparator preparator = mimeMessage -> {
//            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
//            helper.setFrom(fromEmail);
//            helper.setTo(email);
//            helper.setSubject("Password Reset Request");
//
//            String htmlContent = String.format("""
//                <html>
//                    <body>
//                        <h2>Password Reset Request</h2>
//                        <p>Your verification code is: <strong>%s</strong></p>
//                        <p>This code will expire in 2 minutes.</p>
//                    </body>
//                </html>
//                """, code);
//
//            helper.setText(htmlContent, true);
//        };
//
//        javaMailSender.send(preparator);
//    }
}
