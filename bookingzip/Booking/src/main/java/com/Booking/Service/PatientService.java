package com.Booking.Service;

import java.util.List;
import com.Booking.domine.Patient;

public interface PatientService {

    void savePatient(Patient patient);

    List<Patient> getAllPatients();

    void deletePatient(Long id);

}
