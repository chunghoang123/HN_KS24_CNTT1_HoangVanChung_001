package re.edu.hackathon.service;

import org.springframework.data.domain.Page;
import re.edu.hackathon.dto.request.*;
import re.edu.hackathon.dto.response.MedicationResponseDto;

public interface MedicationService {

    MedicationResponseDto create(
            BookRequestDto dto
    );

    Page<MedicationResponseDto> getAll(
            String keyword,
            int page,
            int size
    );

    MedicationResponseDto update(
            Long id,
            BookRequestDto dto
    );

    MedicationResponseDto patch(
            Long id,
            MedicationPatchDto dto
    );

    void delete(Long id);
}