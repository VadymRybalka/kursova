package ua.opnu.labwork2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import ua.opnu.labwork2.entity.AppointmentStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(description = "Модель відповіді з інформацією про медичний прийом")
public class AppointmentResponse {

    @Schema(description = "Унікальний ідентифікатор прийому", example = "1")
    private Long id;

    @Schema(description = "Дата та час прийому", example = "2026-06-15T10:00:00")
    private LocalDateTime appointmentDate;

    @Schema(description = "Статус прийому", example = "SCHEDULED")
    private AppointmentStatus status;

    @Schema(description = "Нотатки лікаря", example = "Пацієнт скаржиться на головний біль")
    private String notes;

    @Schema(description = "ПІБ лікаря", example = "Олег Коваленко")
    private String doctorName;

    @Schema(description = "ПІБ пацієнта", example = "Марія Шевченко")
    private String patientName;
}
