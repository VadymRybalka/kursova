package ua.opnu.labwork2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.opnu.labwork2.dto.AppointmentResponse;
import ua.opnu.labwork2.dto.PatientCreateRequest;
import ua.opnu.labwork2.dto.PatientResponse;
import ua.opnu.labwork2.dto.PatientUpdateRequest;
import ua.opnu.labwork2.entity.Appointment;
import ua.opnu.labwork2.entity.AppointmentStatus;
import ua.opnu.labwork2.entity.Patient;
import ua.opnu.labwork2.exception.ConflictOperationException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.repository.PatientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
    public PatientResponse createPatient(PatientCreateRequest request) {
        Patient patient = new Patient();
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setBirthDate(request.getBirthDate());
        patient.setPhone(request.getPhone());
        return toResponse(patientRepository.save(patient));
    }

    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAll().stream().map(this::toResponse).toList();
    }

    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return toResponse(patient);
    }

    @Transactional
    public PatientResponse updatePatient(Long id, PatientUpdateRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setBirthDate(request.getBirthDate());
        patient.setPhone(request.getPhone());
        return toResponse(patientRepository.save(patient));
    }

    @Transactional
    public void deletePatient(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        boolean hasActiveAppointments = patient.getAppointments().stream()
                .anyMatch(a -> a.getStatus() == AppointmentStatus.SCHEDULED || a.getStatus() == AppointmentStatus.IN_PROGRESS);
        if (hasActiveAppointments) {
            throw new ConflictOperationException("Cannot delete patient with active appointments");
        }
        patientRepository.deleteById(id);
    }

    public List<AppointmentResponse> getPatientAppointments(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return patient.getAppointments().stream().map(this::toAppointmentResponse).toList();
    }

    private PatientResponse toResponse(Patient p) {
        return new PatientResponse(
                p.getId(), p.getFirstName(), p.getLastName(),
                p.getBirthDate(), p.getPhone()
        );
    }

    private AppointmentResponse toAppointmentResponse(Appointment a) {
        return new AppointmentResponse(
                a.getId(), a.getAppointmentDate(), a.getStatus(), a.getNotes(),
                a.getDoctor().getFirstName() + " " + a.getDoctor().getLastName(),
                a.getPatient().getFirstName() + " " + a.getPatient().getLastName()
        );
    }
}
