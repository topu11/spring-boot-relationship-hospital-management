package com.mooncode.hospital.management.service;

import com.mooncode.hospital.management.entity.Patient;
import com.mooncode.hospital.management.entity.type.BloodGroups;
import com.mooncode.hospital.management.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class DatabaseSeeder {
    @Autowired
    private PatientRepository patientRepository;
    @Transactional
    public void dataBaseSeeding() {
        if (patientRepository.count() > 0) return; // avoid duplicate seeds

        List<Patient> patients = new ArrayList<>();

        patients.add(new Patient(
                0L,
                "Alice Johnson",
                LocalDate.of(1990, 5, 15),
                "alice@example.com",
                "FEMALE",
                BloodGroups.A_POS,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Bob Smith",
                LocalDate.of(1985, 3, 22),
                "bob@example.com",
                "MALE",
                BloodGroups.O_POS,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Charlie Brown",
                LocalDate.of(2000, 12, 5),
                "charlie@example.com",
                "MALE",
                BloodGroups.B_NEG,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Diana Prince",
                LocalDate.of(1992, 7, 10),
                "diana@example.com",
                "FEMALE",
                BloodGroups.AB_POS,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Ethan Hunt",
                LocalDate.of(1988, 9, 25),
                "ethan@example.com",
                "MALE",
                BloodGroups.O_NEG,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Fiona Gallagher",
                LocalDate.of(1995, 11, 2),
                "fiona@example.com",
                "FEMALE",
                BloodGroups.B_POS,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "George Miller",
                LocalDate.of(1978, 2, 14),
                "george@example.com",
                "MALE",
                BloodGroups.A_NEG,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Hannah Lee",
                LocalDate.of(1999, 6, 30),
                "hannah@example.com",
                "FEMALE",
                BloodGroups.A_POS,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Ian Wright",
                LocalDate.of(1983, 1, 8),
                "ian@example.com",
                "MALE",
                BloodGroups.AB_NEG,
                (byte) 1,
                null,
                null
        ));

        patients.add(new Patient(
                0L,
                "Julia Roberts",
                LocalDate.of(1991, 4, 18),
                "julia@example.com",
                "FEMALE",
                BloodGroups.O_POS,
                (byte) 1,
                null,
                null
        ));

        try {
            patientRepository.saveAll(patients);
            System.out.println("✅ Patient data seeded successfully.");
        } catch (Exception e) {
            System.err.println("❌ Error seeding patient data: " + e.getMessage());
            e.printStackTrace();
        }


    }
}
