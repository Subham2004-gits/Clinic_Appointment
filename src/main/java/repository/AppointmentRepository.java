package repository;

import entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // You can add custom queries here if needed
    // Example: List<Appointment> findByDoctorId(Long doctorId);
    // Example: List<Appointment> findByPatientId(Long patientId);
}