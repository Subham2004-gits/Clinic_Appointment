package service;
import entity.Prescription;
import java.util.List;

public interface PrescriptionService {

    Prescription createPrescription(Prescription prescription);

    Prescription getPrescriptionById(Long id);

    List<Prescription> getAllPrescriptions();

    Prescription updatePrescription(Long id, Prescription prescription);

    void deletePrescription(Long id);  // <-- Make sure this matches exactly
}

