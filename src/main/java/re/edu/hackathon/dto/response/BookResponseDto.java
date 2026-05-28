package re.edu.hackathon.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MedicationResponseDto {

    private Long id;

    private String name;

    private String manufacturer;

    private Double price;

    private MedicationStatus status;
}