package ma.emsi.elbouaamri.patientmanagementservice.web;

import lombok.AllArgsConstructor;
import lombok.val;
import ma.emsi.elbouaamri.patientmanagementservice.dtos.PatientDto;
import ma.emsi.elbouaamri.patientmanagementservice.entites.Patient;
import ma.emsi.elbouaamri.patientmanagementservice.mapper.PatientMapper;
import ma.emsi.elbouaamri.patientmanagementservice.repositories.PatientRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@AllArgsConstructor
class PatientGraphQLController {
    PatientRepository patientRepository;
    PatientMapper patientMapper;
    @QueryMapping
    public List<Patient> allPatients() { return patientRepository.findAll(); }

    @QueryMapping
    public Patient patientById(@Argument Long id){
        Patient patient= patientRepository.findById(id).orElse(null);
        if (patient==null) throw new RuntimeException(String.format("Patient %s not found ",id));
        return patient ;
    }
    @MutationMapping
    public Patient savePatient(@Argument PatientDto patient){
        Patient c=patientMapper.fromPatientDtoToPatientEntity(patient);
        return patientRepository.save(c);
    }

}

