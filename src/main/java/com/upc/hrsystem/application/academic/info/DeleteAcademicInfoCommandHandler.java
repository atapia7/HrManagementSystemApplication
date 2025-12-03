package com.upc.hrsystem.application.academic.info;

import com.upc.hrsystem.application.academic.info.Command.DeleteAcademicInfoCommand;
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
        if (!repository.findById(cmd.getAcademicInfoId()).isPresent()) {
            throw new IllegalArgumentException("Academic info not found with id: " + cmd.getAcademicInfoId());
        }

        repository.deleteById(cmd.getAcademicInfoId());
    }
}
