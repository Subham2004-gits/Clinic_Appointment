package service;
import entity.Prescription;
import org.springframework.stereotype.Service;
import repository.PrescriptionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    // Constructor Injection
    public PrescriptionServiceImpl(PrescriptionRepository prescriptionRepository) {
        this.prescriptionRepository = prescriptionRepository;
    }

    @Override
    public Prescription createPrescription(Prescription prescription) {
        return prescriptionRepository.save(prescription);
    }

    @Override
    public Prescription getPrescriptionById(Long id) {
        Optional<Prescription> prescription = prescriptionRepository.findById(id);
        return prescription.orElse(null);
    }

    @Override
    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    @Override
    public Prescription updatePrescription(Long id, Prescription prescriptionDetails) {
        return prescriptionRepository.findById(id)
                .map(prescription -> {
                    prescription.setAppointmentId(prescriptionDetails.getAppointmentId());
                    prescription.setDoctorId(prescriptionDetails.getDoctorId());
                    prescription.setPatientId(prescriptionDetails.getPatientId());
                    prescription.setMedication(prescriptionDetails.getMedication());
                    prescription.setDosage(prescriptionDetails.getDosage());
                    prescription.setInstructions(prescriptionDetails.getInstructions());
                    prescription.setUpdatedAt(prescriptionDetails.getUpdatedAt());
                    return prescriptionRepository.save(prescription);
                })
                .orElse(null);
    }

    @Override
    public void deletePrescription(Long id) {
        prescriptionRepository.deleteById(id);
    }
}
