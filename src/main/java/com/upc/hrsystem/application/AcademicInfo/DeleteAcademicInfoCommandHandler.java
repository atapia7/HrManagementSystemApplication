package com.upc.hrsystem.application.AcademicInfo;

import com.upc.hrsystem.application.AcademicInfo.Command.DeleteAcademicInfoCommand;
import com.upc.hrsystem.domain.entity.AcademicInfo;
import com.upc.hrsystem.domain.repository.AcademicInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DeleteAcademicInfoCommandHandler {

    private final AcademicInfoRepository repository;

    public void handle(DeleteAcademicInfoCommand cmd) {
        AcademicInfo academicInfo = repository.findById(cmd.getId())
                .orElseThrow(() -> new IllegalArgumentException("AcademicInfo not found"));

        repository.deleteById(academicInfo.getId());
    }
}