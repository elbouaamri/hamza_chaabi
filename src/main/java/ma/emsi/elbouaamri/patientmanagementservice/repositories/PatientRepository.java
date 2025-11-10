package ma.emsi.elbouaamri.patientmanagementservice.repositories;

import ma.emsi.elbouaamri.patientmanagementservice.entites.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
