package com.Booking.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Booking.Repository.PatientRepository;
import com.Booking.domine.Patient;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository repo;
 
    @Override
    public void savePatient(Patient patient) {

        if (patient.getId() == null) {
            int count = repo.findAll().size();
            patient.setTime_slote("Token-" + (count + 1));
        }

        repo.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    @Override
    public void deletePatient(Long id) {
        repo.deleteById(id);

 
        updateQueue();
    }

    private void updateQueue() {
        List<Patient> list = repo.findAll();

        int i = 1;
        for (Patient p : list) {
            p.setTime_slote("Token-" + i);
            i++;
        }

        repo.saveAll(list);
    }
}