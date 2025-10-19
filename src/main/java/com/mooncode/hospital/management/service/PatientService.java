package com.mooncode.hospital.management.service;

import com.mooncode.hospital.management.entity.Patient;
import com.mooncode.hospital.management.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Transactional
    public Patient getPatientByID(long id)
    {
        Patient p1=patientRepository.findById(id).orElseThrow(()->new EntityNotFoundException("paiten not found"+id));
        //p1.setName("Touhidul khan");
        return p1;
    }
    public Patient getPatientByName(String name)
    {
        Optional<Patient> p1=patientRepository.findByName(name);
        return p1.orElse(null);
    }
}
