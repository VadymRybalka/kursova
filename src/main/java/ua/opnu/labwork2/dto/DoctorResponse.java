package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Модель відповіді з інформацією про лікаря")
public class DoctorResponse {

    @Schema(description = "Унікальний ідентифікатор лікаря", example = "1")
    private Long id;

    @Schema(description = "Ім'я лікаря", example = "Олег")
    private String firstName;

    @Schema(description = "Прізвище лікаря", example = "Коваленко")
    private String lastName;

    @Schema(description = "Спеціалізація лікаря", example = "Кардіолог")
    private String specialization;

    @Schema(description = "Електронна пошта", example = "kovalenko@clinic.ua")
    private String email;

    @Schema(description = "Назва відділення", example = "Кардіологічне відділення")
    private String departmentName;
}
