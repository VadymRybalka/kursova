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
import ua.opnu.labwork2.dto.DoctorCreateRequest;
import ua.opnu.labwork2.dto.DoctorResponse;
import ua.opnu.labwork2.dto.DoctorUpdateRequest;
import ua.opnu.labwork2.service.DoctorService;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
@Tag(name = "Лікарі", description = "Операції для створення, перегляду, оновлення та видалення лікарів, а також перегляду їхніх прийомів")
public class DoctorController {
    private final DoctorService doctorService;

    @PostMapping
    @Operation(summary = "Створити нового лікаря", description = "Додає нового лікаря до системи. Електронна пошта повинна бути унікальною. Можна вказати ID відділення для прив'язки.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Лікаря успішно створено",
                    content = @Content(schema = @Schema(implementation = DoctorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Відділення з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Лікар із таким email вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<DoctorResponse> createDoctor(@Valid @RequestBody DoctorCreateRequest request) {
        DoctorResponse created = doctorService.createDoctor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "Отримати список лікарів", description = "Повертає масив усіх зареєстрованих лікарів.")
    @ApiResponse(responseCode = "200", description = "Список лікарів успішно отримано")
    public ResponseEntity<List<DoctorResponse>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримати лікаря за ID", description = "Повертає детальну інформацію про лікаря за його унікальним ідентифікатором, включаючи назву відділення.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Лікаря успішно знайдено",
                    content = @Content(schema = @Schema(implementation = DoctorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Лікаря з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<DoctorResponse> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані лікаря", description = "Дозволяє змінити ім'я, прізвище, спеціалізацію, email або відділення лікаря. Email повинен залишатися унікальним.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані лікаря успішно оновлено",
                    content = @Content(schema = @Schema(implementation = DoctorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Невалідні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Лікаря або відділення за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Новий email вже зайнятий іншим лікарем",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<DoctorResponse> updateDoctor(@PathVariable Long id,
                                                        @Valid @RequestBody DoctorUpdateRequest request) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалити лікаря", description = "Видаляє лікаря з системи. Не можна видалити лікаря з активними (запланованими або в процесі) прийомами.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Лікаря успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Лікаря за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Не можна видалити лікаря з активними прийомами",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/appointments")
    @Operation(summary = "Отримати прийоми лікаря", description = "Повертає список усіх медичних прийомів, призначених на вказаного лікаря.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список прийомів успішно отримано",
                    content = @Content(schema = @Schema(implementation = AppointmentResponse.class))),
            @ApiResponse(responseCode = "404", description = "Лікаря за вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<AppointmentResponse>> getDoctorAppointments(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorAppointments(id));
    }
}
