package com.Booking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Booking.domine.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

}
