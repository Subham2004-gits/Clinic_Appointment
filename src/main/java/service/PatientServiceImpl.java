package service;

import entity.Patient;
import repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    // Constructor Injection (preferred way)
    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public Patient getPatientById(Long id) {
        Optional<Patient> patient = patientRepository.findById(id);
        return patient.orElse(null);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Patient updatePatient(Long id, Patient patientDetails) {
        return patientRepository.findById(id)
                .map(existingPatient -> {
                    existingPatient.setFirstName(patientDetails.getFirstName());
                    existingPatient.setLastName(patientDetails.getLastName());
                    existingPatient.setEmail(patientDetails.getEmail());
                    existingPatient.setPhone(patientDetails.getPhone());
                    existingPatient.setDob(patientDetails.getDob());
                    existingPatient.setGender(patientDetails.getGender());
                    existingPatient.setAddress(patientDetails.getAddress());
                    existingPatient.setUpdatedAt(patientDetails.getUpdatedAt());
                    return patientRepository.save(existingPatient);
                })
                .orElse(null);
    }

    @Override
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}