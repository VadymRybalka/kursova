package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Schema(description = "Модель відповіді з інформацією про пацієнта")
public class PatientResponse {

    @Schema(description = "Унікальний ідентифікатор пацієнта", example = "1")
    private Long id;

    @Schema(description = "Ім'я пацієнта", example = "Марія")
    private String firstName;

    @Schema(description = "Прізвище пацієнта", example = "Шевченко")
    private String lastName;

    @Schema(description = "Дата народження пацієнта", example = "1990-05-15")
    private LocalDate birthDate;

    @Schema(description = "Номер телефону пацієнта", example = "+380501234567")
    private String phone;
}
