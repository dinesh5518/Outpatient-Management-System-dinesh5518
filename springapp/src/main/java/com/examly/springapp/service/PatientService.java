package com.examly.springapp.service;

import com.examly.springapp.model.Patient;

public interface PatientService {

    Patient save(Patient patient);

    Patient findById(Long id);

    Patient update(Long id, Patient patient);
}
