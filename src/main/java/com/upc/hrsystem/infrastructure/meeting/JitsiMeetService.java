package com.upc.hrsystem.infrastructure.meeting;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class JitsiMeetService {

    private static final String JITSI_BASE_URL = "https://meet.jit.si/";
    private static final String ROOM_PREFIX = "HRSystem-Interview-";

    /**
     * Genera un link único de reunión Jitsi Meet
     * @param candidateName nombre del candidato (opcional, para hacer el link más descriptivo)
     * @param jobTitle título del puesto (opcional)
     * @return URL completa de la reunión
     */
    public String generateMeetingLink(String candidateName, String jobTitle) {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        // Limpiar nombres para URL (remover espacios y caracteres especiales)
        String cleanName = cleanForUrl(candidateName);
        String cleanJob = cleanForUrl(jobTitle);

        String roomName = ROOM_PREFIX + cleanJob + "-" + cleanName + "-" + timestamp + "-" + uniqueId;

        return JITSI_BASE_URL + roomName;
    }

    /**
     * Genera un link simple con solo un identificador único
     * @return URL completa de la reunión
     */
    public String generateSimpleMeetingLink() {
        String uniqueId = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        return JITSI_BASE_URL + ROOM_PREFIX + uniqueId;
    }

    /**
     * Limpia un string para ser usado en URL
     */
    private String cleanForUrl(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "");
        if (cleaned.isEmpty()) {
            return "";
        }
        return cleaned.substring(0, Math.min(cleaned.length(), 15));
    }
}
