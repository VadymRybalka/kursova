package ua.opnu.labwork2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.opnu.labwork2.dto.AppointmentResponse;
import ua.opnu.labwork2.dto.DoctorCreateRequest;
import ua.opnu.labwork2.dto.DoctorResponse;
import ua.opnu.labwork2.dto.DoctorUpdateRequest;
import ua.opnu.labwork2.entity.Appointment;
import ua.opnu.labwork2.entity.AppointmentStatus;
import ua.opnu.labwork2.entity.Department;
import ua.opnu.labwork2.entity.Doctor;
import ua.opnu.labwork2.exception.ConflictOperationException;
import ua.opnu.labwork2.exception.DuplicateResourceException;
import ua.opnu.labwork2.exception.ResourceNotFoundException;
import ua.opnu.labwork2.repository.DepartmentRepository;
import ua.opnu.labwork2.repository.DoctorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public DoctorResponse createDoctor(DoctorCreateRequest request) {
        if (doctorRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Doctor with email " + request.getEmail() + " already exists");
        }
        Doctor doctor = new Doctor();
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setEmail(request.getEmail());
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + request.getDepartmentId()));
            doctor.setDepartment(department);
        }
        Doctor saved = doctorRepository.save(doctor);
        return toResponse(saved);
    }

    public List<DoctorResponse> getAllDoctors() {
        return doctorRepository.findAll().stream().map(this::toResponse).toList();
    }

    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        return toResponse(doctor);
    }

    @Transactional
    public DoctorResponse updateDoctor(Long id, DoctorUpdateRequest request) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        if (!doctor.getEmail().equals(request.getEmail())
                && doctorRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Doctor with email " + request.getEmail() + " already exists");
        }
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setEmail(request.getEmail());
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + request.getDepartmentId()));
            doctor.setDepartment(department);
        } else {
            doctor.setDepartment(null);
        }
        return toResponse(doctorRepository.save(doctor));
    }

    @Transactional
    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        boolean hasActiveAppointments = doctor.getAppointments().stream()
                .anyMatch(a -> a.getStatus() == AppointmentStatus.SCHEDULED || a.getStatus() == AppointmentStatus.IN_PROGRESS);
        if (hasActiveAppointments) {
            throw new ConflictOperationException("Cannot delete doctor with active appointments");
        }
        doctorRepository.deleteById(id);
    }

    public List<AppointmentResponse> getDoctorAppointments(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        return doctor.getAppointments().stream().map(this::toAppointmentResponse).toList();
    }

    private DoctorResponse toResponse(Doctor d) {
        return new DoctorResponse(
                d.getId(), d.getFirstName(), d.getLastName(),
                d.getSpecialization(), d.getEmail(),
                d.getDepartment() != null ? d.getDepartment().getName() : null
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
