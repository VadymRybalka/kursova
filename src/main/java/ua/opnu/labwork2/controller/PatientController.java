package ua.opnu.labwork2.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork2.dto.ApiErrorResponse;
import ua.opnu.labwork2.dto.AppointmentResponse;
import ua.opnu.labwork2.dto.PatientCreateRequest;
import ua.opnu.labwork2.dto.PatientResponse;
import ua.opnu.labwork2.dto.PatientUpdateRequest;
import ua.opnu.labwork2.service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
@Tag(name = "Пацієнти", description = "Операції для створення, перегляду, оновлення та видалення пацієнтів, а також перегляду їхніх прийомів")
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    @Operation(summary = "Створити нового пацієнта", description = "Додає нового пацієнта до системи. Всі поля є обов'язковими.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Пацієнта успішно створено",
                    content = @Content(schema = @Schema(implementation = PatientResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<PatientResponse> createPatient(@Valid @RequestBody PatientCreateRequest request) {
        PatientResponse created = patientService.createPatient(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "Отримати список пацієнтів", description = "Повертає масив усіх зареєстрованих пацієнтів.")
    @ApiResponse(responseCode = "200", description = "Список пацієнтів успішно отримано")
    public ResponseEntity<List<PatientResponse>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати пацієнта за ID", description = "Повертає детальну інформацію про пацієнта за його унікальним ідентифікатором.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пацієнта успішно знайдено",
                    content = @Content(schema = @Schema(implementation = PatientResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пацієнта з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<PatientResponse> getPatientById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані пацієнта", description = "Дозволяє змінити ім'я, прізвище, дату народження або телефон пацієнта.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані пацієнта успішно оновлено",
                    content = @Content(schema = @Schema(implementation = PatientResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пацієнта за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable Long id,
                                                          @Valid @RequestBody PatientUpdateRequest request) {
        return ResponseEntity.ok(patientService.updatePatient(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити пацієнта", description = "Видаляє пацієнта з системи. Не можна видалити пацієнта з активними прийомами.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Пацієнта успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Пацієнта за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Не можна видалити пацієнта з активними прийомами",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/appointments")
    @Operation(summary = "Отримати прийоми пацієнта", description = "Повертає список усіх медичних прийомів, запланованих для вказаного пацієнта.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список прийомів успішно отримано",
                    content = @Content(schema = @Schema(implementation = AppointmentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пацієнта за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<AppointmentResponse>> getPatientAppointments(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatientAppointments(id));
    }
}
