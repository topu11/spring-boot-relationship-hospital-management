package com.mooncode.hospital.management;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mooncode.hospital.management.entity.Patient;
import com.mooncode.hospital.management.entity.type.BloodGroups;
import com.mooncode.hospital.management.repository.PatientRepository;
import com.mooncode.hospital.management.service.DatabaseSeeder;
import com.mooncode.hospital.management.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
public class PatientRepositoryTest {
   @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;

    @Autowired
    private DatabaseSeeder databaseSeeder;
   @Test
    public  void patientTest()
    {
        List<Patient> patients=patientRepository.findAll();
        System.out.println(patients);
    }
   @Test
    public  void patientServiceGetBYIDTest()
   {
       //System.out.println(patientService.getPatientByID(6L));
       //System.out.println(patientService.getPatientByName("Alice Johnson"));
       List<Patient> patientList=patientRepository.findByNameContaining("Alice Johnson");
       if(!patientList.isEmpty())
       {
           for (Patient patient:patientList)
           {
               System.out.println(patient);
           }
       }

   }

    @Test
    public  void dataBaseSeeding()
    {
        databaseSeeder.dataBaseSeeding();
    }


}
