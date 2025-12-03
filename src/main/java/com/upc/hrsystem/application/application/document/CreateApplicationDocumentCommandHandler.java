package com.upc.hrsystem.application.application.document;

import com.upc.hrsystem.application.application.document.Command.CreateApplicationDocumentCommand;
import com.upc.hrsystem.domain.entity.Application;
import com.upc.hrsystem.domain.entity.ApplicationDocument;
import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.repository.ApplicationDocumentRepository;
import com.upc.hrsystem.domain.repository.ApplicationRepository;
import com.upc.hrsystem.domain.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CreateApplicationDocumentCommandHandler {
    private final ApplicationDocumentRepository repository;
    private final ApplicationRepository applicationRepository;
    private final AppUserRepository userRepository;

    public Long handle(CreateApplicationDocumentCommand cmd) {
        // Buscar la aplicación
        Application application = applicationRepository.findById(cmd.getApplicationId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found with id: " + cmd.getApplicationId()));

        // Buscar el usuario que sube el documento (opcional)
        AppUser uploadedBy = null;
        if (cmd.getUploadedById() != null) {
            uploadedBy = userRepository.findById(cmd.getUploadedById())
                    .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + cmd.getUploadedById()));
        }

        ApplicationDocument document = ApplicationDocument.create(
                application,
                cmd.getDocumentType(),
                cmd.getFileName(),
                cmd.getFilePath(),
                cmd.getFileUrl(),
                cmd.getFileSizeBytes(),
                cmd.getMimeType(),
                cmd.getIsMainCV() != null ? cmd.getIsMainCV() : false,
                cmd.getFileHash(),
                uploadedBy
        );

        repository.save(document);

        return document.getId();
    }
}
