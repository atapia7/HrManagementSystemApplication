package com.upc.hrsystem.infrastructure.email;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

@Service
@RequiredArgsConstructor
public class ThymeleafEmailService {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    public void sendStatusEmail(String to, String name, String jobTitle, String status) {

        Context ctx = new Context();
        ctx.setVariable("name", name);
        ctx.setVariable("job", jobTitle);

        // Nombre del template según el estado
        String template = "application-status/" + status + ".html";

        String html = templateEngine.process(template, ctx);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject("Actualización de tu postulación - HR System");
            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Error enviando correo", e);
        }
    }
}
