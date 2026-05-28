package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class MedicationRequestDto {

    @NotBlank(message = "Tên thuốc không được để trống")
    private String name;

    @NotBlank(message = "Nhà sản xuất không được để trống")
    private String manufacturer;

    @NotNull(message = "Giá không được để trống")
    @Positive(message = "Giá phải lớn hơn 0")
    private Double price;

    @NotNull(message = "Trạng thái không được để trống")
    private MedicationStatus status;
}