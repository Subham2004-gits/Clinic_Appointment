package service;

import entity.Doctor;
import java.util.List;
//import org.springframework.data.jpa.repository.JpaRepository;


public interface DoctorService {
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(Long id);
    Doctor saveDoctor(Doctor doctor);
    Doctor updateDoctor(Long id, Doctor doctorDetails);
    void deleteDoctor(Long id);
}
