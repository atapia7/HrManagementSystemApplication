package com.upc.hrsystem.application.Interview;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.entity.Interview;
import com.upc.hrsystem.domain.enums.ApplicationStatus;
import com.upc.hrsystem.domain.enums.InterviewStatus;
import com.upc.hrsystem.domain.enums.InterviewType;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.domain.repository.InterviewRepository;
import com.upc.hrsystem.infrastructure.DTOs.Interview.ScheduleInterviewRequest;
import com.upc.hrsystem.infrastructure.DTOs.Interview.ScheduleInterviewResponse;
import com.upc.hrsystem.infrastructure.email.ThymeleafEmailService;
import com.upc.hrsystem.infrastructure.meeting.JitsiMeetService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InterviewService {

    private final ApplicationRepository applicationRepository;
    private final AppUserRepository appUserRepository;
    private final InterviewRepository interviewRepository;
    private final ThymeleafEmailService emailService;
    private final JitsiMeetService jitsiMeetService;

    // ==================== QUERIES ====================

    public List<Interview> findAll() {
        return interviewRepository.findAllWithRelations();
    }

    public Interview findById(Long id) {
        return interviewRepository.findByIdWithRelations(id)
                .orElseThrow(() -> new IllegalArgumentException("Interview not found with id: " + id));
    }

    public List<Interview> findByApplicationId(Long applicationId) {
        return interviewRepository.findByApplicationIdWithRelations(applicationId);
    }

    public List<Interview> findByInterviewerId(Long interviewerId) {
        return interviewRepository.findByInterviewerIdWithRelations(interviewerId);
    }

    public List<Interview> findByStatus(InterviewStatus status) {
        return interviewRepository.findByStatusWithRelations(status);
    }

    // ==================== COMMANDS ====================

    @Transactional
    public ScheduleInterviewResponse scheduleInterview(ScheduleInterviewRequest request) {
        // Obtener la aplicación
        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + request.getApplicationId()));

        // Obtener el entrevistador
        AppUser interviewer = appUserRepository.findById(request.getInterviewerId())
                .orElseThrow(() -> new IllegalArgumentException("Interviewer not found with id: " + request.getInterviewerId()));

        // Obtener datos del candidato y puesto
        String candidateName = application.getAppUser().getFirstName() + " " + application.getAppUser().getLastName();
        String candidateEmail = application.getAppUser().getEmail();
        String jobTitle = application.getJobPosting().getTitle();
        String interviewerName = interviewer.getFirstName() + " " + interviewer.getLastName();

        log.info("Scheduling interview for application {} - Candidate: {} - Job: {} - Interviewer: {}",
                application.getId(), candidateName, jobTitle, interviewerName);

        // Generar link de Jitsi Meet
        String meetingLink = jitsiMeetService.generateMeetingLink(candidateName, jobTitle);

        // Parsear fecha y hora para guardar en BD
        LocalDateTime scheduledDate = parseDateTime(request.getInterviewDate(), request.getInterviewTime());

        // Crear la entrevista
        Interview interview = Interview.builder()
                .application(application)
                .interviewer(interviewer)
                .scheduledDate(scheduledDate)
                .durationMinutes(request.getDurationMinutes() != null ? request.getDurationMinutes() : 60)
                .location(meetingLink)
                .meetingLink(meetingLink)
                .interviewType(request.getInterviewType() != null ? request.getInterviewType() : InterviewType.VIRTUAL)
                .status(InterviewStatus.SCHEDULED)
                .notes(request.getNotes())
                .reminderSentToCandidate(false)
                .reminderSentToInterviewer(false)
                .createdAt(LocalDateTime.now())
                .build();

        Interview savedInterview = interviewRepository.save(interview);
        log.info("Interview saved with id: {}", savedInterview.getId());

        // Actualizar estado de la aplicación a INTERVIEW
        application.setStatus(ApplicationStatus.INTERVIEW);
        application.setUpdatedAt(LocalDateTime.now());
        applicationRepository.save(application);

        // Enviar email con link de Jitsi Meet
        emailService.sendInterviewEmail(
                candidateEmail,
                candidateName,
                jobTitle,
                request.getInterviewDate(),
                request.getInterviewTime()
        );

        log.info("Interview scheduled successfully. Meeting link: {}", meetingLink);

        return ScheduleInterviewResponse.builder()
                .interviewId(savedInterview.getId())
                .applicationId(application.getId())
                .candidateName(candidateName)
                .candidateEmail(candidateEmail)
                .jobTitle(jobTitle)
                .interviewDate(request.getInterviewDate())
                .interviewTime(request.getInterviewTime())
                .meetingLink(meetingLink)
                .interviewerName(interviewerName)
                .build();
    }

    @Transactional
    public Interview updateInterview(Long id, String interviewDate, String interviewTime,
                                     Integer durationMinutes, InterviewType interviewType,
                                     String notes, String location) {
        Interview interview = findById(id);

        if (interview.getStatus() == InterviewStatus.COMPLETED ||
            interview.getStatus() == InterviewStatus.CANCELLED) {
            throw new IllegalStateException("Cannot update a completed or cancelled interview");
        }

        if (interviewDate != null && interviewTime != null) {
            LocalDateTime newScheduledDate = parseDateTime(interviewDate, interviewTime);
            interview.setScheduledDate(newScheduledDate);
        }

        if (durationMinutes != null) {
            interview.setDurationMinutes(durationMinutes);
        }

        if (interviewType != null) {
            interview.setInterviewType(interviewType);
        }

        if (notes != null) {
            interview.setNotes(notes);
        }

        if (location != null) {
            interview.setLocation(location);
        }

        interview.setUpdatedAt(LocalDateTime.now());
        return interviewRepository.save(interview);
    }

    @Transactional
    public Interview rescheduleInterview(Long id, String newDate, String newTime) {
        Interview interview = findById(id);

        if (interview.getStatus() == InterviewStatus.COMPLETED ||
            interview.getStatus() == InterviewStatus.CANCELLED) {
            throw new IllegalStateException("Cannot reschedule a completed or cancelled interview");
        }

        LocalDateTime newScheduledDate = parseDateTime(newDate, newTime);
        interview.setScheduledDate(newScheduledDate);
        interview.setUpdatedAt(LocalDateTime.now());

        Interview savedInterview = interviewRepository.save(interview);
        log.info("Interview {} rescheduled to {}", id, newScheduledDate);

        // Enviar correo de reagendamiento al candidato
        String candidateName = interview.getApplication().getAppUser().getFirstName() + " " +
                               interview.getApplication().getAppUser().getLastName();
        String candidateEmail = interview.getApplication().getAppUser().getEmail();
        String jobTitle = interview.getApplication().getJobPosting().getTitle();

        emailService.sendInterviewRescheduledEmail(
                candidateEmail,
                candidateName,
                jobTitle,
                newDate,
                newTime,
                interview.getMeetingLink()
        );
        log.info("Rescheduled email sent to {}", candidateEmail);

        return savedInterview;
    }

    @Transactional
    public Interview completeInterview(Long id, String feedback, Integer rating) {
        Interview interview = findById(id);

        if (interview.getStatus() != InterviewStatus.SCHEDULED) {
            throw new IllegalStateException("Only scheduled interviews can be completed");
        }

        interview.setStatus(InterviewStatus.COMPLETED);
        interview.setFeedback(feedback);
        interview.setRating(rating);
        interview.setCompletedDate(LocalDateTime.now());
        interview.setUpdatedAt(LocalDateTime.now());

        log.info("Interview {} completed with rating {}", id, rating);
        return interviewRepository.save(interview);
    }

    @Transactional
    public Interview cancelInterview(Long id) {
        Interview interview = findById(id);

        if (interview.getStatus() == InterviewStatus.COMPLETED) {
            throw new IllegalStateException("Cannot cancel a completed interview");
        }

        // Obtener datos antes de cancelar
        String candidateName = interview.getApplication().getAppUser().getFirstName() + " " +
                               interview.getApplication().getAppUser().getLastName();
        String candidateEmail = interview.getApplication().getAppUser().getEmail();
        String jobTitle = interview.getApplication().getJobPosting().getTitle();
        String interviewDate = interview.getScheduledDate().toLocalDate().toString();
        String interviewTime = interview.getScheduledDate().toLocalTime().toString();

        interview.setStatus(InterviewStatus.CANCELLED);
        interview.setUpdatedAt(LocalDateTime.now());

        Interview savedInterview = interviewRepository.save(interview);
        log.info("Interview {} cancelled", id);

        // Enviar correo de cancelación al candidato
        emailService.sendInterviewCancelledEmail(
                candidateEmail,
                candidateName,
                jobTitle,
                interviewDate,
                interviewTime
        );
        log.info("Cancellation email sent to {}", candidateEmail);

        return savedInterview;
    }

    @Transactional
    public void deleteInterview(Long id) {
        Interview interview = findById(id);
        interviewRepository.deleteById(id);
        log.info("Interview {} deleted", id);
    }

    /**
     * Envía correo de finalista al candidato
     */
    public void sendFinalistNotification(Long interviewId, String customMessage) {
        Interview interview = findById(interviewId);

        String candidateName = interview.getApplication().getAppUser().getFirstName() + " " +
                               interview.getApplication().getAppUser().getLastName();
        String candidateEmail = interview.getApplication().getAppUser().getEmail();
        String jobTitle = interview.getApplication().getJobPosting().getTitle();

        emailService.sendFinalistEmail(candidateEmail, candidateName, jobTitle, customMessage);
        log.info("Finalist notification sent to {} for interview {}", candidateEmail, interviewId);
    }

    /**
     * Envía correo de rechazo al candidato
     */
    public void sendRejectedNotification(Long interviewId, String customMessage) {
        Interview interview = findById(interviewId);

        String candidateName = interview.getApplication().getAppUser().getFirstName() + " " +
                               interview.getApplication().getAppUser().getLastName();
        String candidateEmail = interview.getApplication().getAppUser().getEmail();
        String jobTitle = interview.getApplication().getJobPosting().getTitle();

        emailService.sendRejectedEmail(candidateEmail, candidateName, jobTitle, customMessage);
        log.info("Rejection notification sent to {} for interview {}", candidateEmail, interviewId);
    }

    private LocalDateTime parseDateTime(String date, String time) {
        log.debug("Parsing date: '{}' and time: '{}'", date, time);

        // Normalizar el tiempo (agregar espacio antes de AM/PM si no existe)
        String normalizedTime = time.trim()
                .toUpperCase()
                .replaceAll("(\\d)(AM|PM)", "$1 $2")  // "09:00AM" -> "09:00 AM"
                .replaceAll("\\s+", " ");             // Múltiples espacios a uno solo

        try {
            LocalDate parsedDate = null;

            // Parsear la fecha
            if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                // Formato ISO: 2025-12-05
                parsedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } else if (date.matches("\\d{2}/\\d{2}/\\d{4}")) {
                // Formato: 05/12/2025
                parsedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } else if (date.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {
                // Formato: 5/12/2025 o 05/2/2025
                parsedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("d/M/yyyy"));
            }

            if (parsedDate == null) {
                log.warn("Could not parse date: {}", date);
                return LocalDateTime.now().plusDays(1);
            }

            // Parsear la hora
            java.time.LocalTime parsedTime = null;

            // Intentar varios formatos de hora
            String[] timeFormats = {
                    "hh:mm a",    // 09:00 AM
                    "h:mm a",     // 9:00 AM
                    "HH:mm",      // 09:00 (24 horas)
                    "H:mm",       // 9:00 (24 horas)
                    "hh:mma",     // 09:00AM (sin espacio)
                    "h:mma"       // 9:00AM (sin espacio)
            };

            for (String format : timeFormats) {
                try {
                    parsedTime = java.time.LocalTime.parse(normalizedTime, DateTimeFormatter.ofPattern(format));
                    break;
                } catch (Exception ignored) {
                    // Intentar siguiente formato
                }
            }

            if (parsedTime == null) {
                log.warn("Could not parse time: {}, using 09:00", time);
                parsedTime = java.time.LocalTime.of(9, 0);
            }

            LocalDateTime result = LocalDateTime.of(parsedDate, parsedTime);
            log.debug("Parsed datetime: {}", result);
            return result;

        } catch (Exception e) {
            log.warn("Could not parse date/time: {} {}, error: {}", date, time, e.getMessage());
            return LocalDateTime.now().plusDays(1).withHour(9).withMinute(0);
        }
    }
}
