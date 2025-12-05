package com.upc.hrsystem.infrastructure.email;

import com.upc.hrsystem.infrastructure.meeting.JitsiMeetService;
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
    private final JitsiMeetService jitsiMeetService;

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

    /**
     * Envía email de entrevista con link de Jitsi Meet
     */
    public String sendInterviewEmail(String to, String name, String jobTitle, String interviewDate, String interviewTime) {
        String meetingLink = jitsiMeetService.generateMeetingLink(name, jobTitle);

        Context ctx = new Context();
        ctx.setVariable("name", name);
        ctx.setVariable("job", jobTitle);
        ctx.setVariable("meetingLink", meetingLink);
        ctx.setVariable("interviewDate", interviewDate);
        ctx.setVariable("interviewTime", interviewTime);

        String template = "application-status/INTERVIEW.html";
        String html = templateEngine.process(template, ctx);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject("Invitación a Entrevista - " + jobTitle + " - HR System");
            helper.setText(html, true);

            mailSender.send(message);

            return meetingLink;

        } catch (Exception e) {
            throw new RuntimeException("Error enviando correo de entrevista", e);
        }
    }

    /**
     * Envía email de entrevista reagendada
     */
    public void sendInterviewRescheduledEmail(String to, String name, String jobTitle,
                                               String interviewDate, String interviewTime, String meetingLink) {
        Context ctx = new Context();
        ctx.setVariable("name", name);
        ctx.setVariable("job", jobTitle);
        ctx.setVariable("meetingLink", meetingLink);
        ctx.setVariable("interviewDate", interviewDate);
        ctx.setVariable("interviewTime", interviewTime);

        String template = "interview/RESCHEDULED.html";
        String html = templateEngine.process(template, ctx);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject("Entrevista Reagendada - " + jobTitle + " - HR System");
            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Error enviando correo de entrevista reagendada", e);
        }
    }

    /**
     * Envía email de entrevista cancelada
     */
    public void sendInterviewCancelledEmail(String to, String name, String jobTitle,
                                             String interviewDate, String interviewTime) {
        Context ctx = new Context();
        ctx.setVariable("name", name);
        ctx.setVariable("job", jobTitle);
        ctx.setVariable("interviewDate", interviewDate);
        ctx.setVariable("interviewTime", interviewTime);

        String template = "interview/CANCELLED.html";
        String html = templateEngine.process(template, ctx);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject("Entrevista Cancelada - " + jobTitle + " - HR System");
            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Error enviando correo de entrevista cancelada", e);
        }
    }

    /**
     * Envía email de candidato finalista
     */
    public void sendFinalistEmail(String to, String name, String jobTitle, String customMessage) {
        Context ctx = new Context();
        ctx.setVariable("name", name);
        ctx.setVariable("job", jobTitle);
        ctx.setVariable("message", customMessage);

        String template = "interview/FINALIST.html";
        String html = templateEngine.process(template, ctx);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject("¡Felicitaciones! Eres Finalista - " + jobTitle + " - HR System");
            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Error enviando correo de finalista", e);
        }
    }

    /**
     * Envía email de candidato rechazado
     */
    public void sendRejectedEmail(String to, String name, String jobTitle, String customMessage) {
        Context ctx = new Context();
        ctx.setVariable("name", name);
        ctx.setVariable("job", jobTitle);
        ctx.setVariable("message", customMessage);

        String template = "interview/REJECTED.html";
        String html = templateEngine.process(template, ctx);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(to);
            helper.setSubject("Actualización de tu Proceso de Selección - " + jobTitle + " - HR System");
            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Error enviando correo de rechazo", e);
        }
    }
}
