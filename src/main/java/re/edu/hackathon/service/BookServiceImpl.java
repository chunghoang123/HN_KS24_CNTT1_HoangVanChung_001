package re.edu.hackathon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import re.edu.hackathon.dto.request.*;
import re.edu.hackathon.dto.response.MedicationResponseDto;
import re.edu.hackathon.exception.CustomException;
import re.edu.hackathon.repository.MedicationRepository;

@Service
@RequiredArgsConstructor
public class MedicationServiceImpl
        implements MedicationService {

    private final MedicationRepository medicationRepository;

    @Override
    public MedicationResponseDto create(
            BookRequestDto dto
    ) {

        Medication medication = Medication.builder()
                .name(dto.getName())
                .manufacturer(dto.getManufacturer())
                .price(dto.getPrice())
                .status(dto.getStatus())
                .isDeleted(false)
                .build();

        medicationRepository.save(medication);

        return mapToDto(medication);
    }

    @Override
    public Page<MedicationResponseDto> getAll(
            String keyword,
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        return medicationRepository
                .search(keyword, pageable)
                .map(this::mapToDto);
    }

    @Override
    public MedicationResponseDto update(
            Long id,
            BookRequestDto dto
    ) {

        Medication medication =
                medicationRepository.findById(id)
                        .orElseThrow(() ->
                                new CustomException(
                                        "Medication không tồn tại"
                                ));

        medication.setName(dto.getName());
        medication.setManufacturer(dto.getManufacturer());
        medication.setPrice(dto.getPrice());
        medication.setStatus(dto.getStatus());

        medicationRepository.save(medication);

        return mapToDto(medication);
    }

    @Override
    public MedicationResponseDto patch(
            Long id,
            MedicationPatchDto dto
    ) {

        Medication medication =
                medicationRepository.findById(id)
                        .orElseThrow(() ->
                                new CustomException(
                                        "Medication không tồn tại"
                                ));

        if (dto.getName() != null) {
            medication.setName(dto.getName());
        }

        if (dto.getManufacturer() != null) {
            medication.setManufacturer(dto.getManufacturer());
        }

        if (dto.getPrice() != null) {
            medication.setPrice(dto.getPrice());
        }

        if (dto.getStatus() != null) {
            medication.setStatus(dto.getStatus());
        }

        medicationRepository.save(medication);

        return mapToDto(medication);
    }

    @Override
    public void delete(Long id) {

        Medication medication =
                medicationRepository.findById(id)
                        .orElseThrow(() ->
                                new CustomException(
                                        "Medication không tồn tại"
                                ));

        medication.setIsDeleted(true);

        medicationRepository.save(medication);
    }

    private MedicationResponseDto mapToDto(
            Medication medication
    ) {

        return MedicationResponseDto.builder()
                .id(medication.getId())
                .name(medication.getName())
                .manufacturer(medication.getManufacturer())
                .price(medication.getPrice())
                .status(medication.getStatus())
                .build();
    }
}