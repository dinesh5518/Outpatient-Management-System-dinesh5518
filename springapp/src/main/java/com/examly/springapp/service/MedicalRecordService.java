package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService {

    MedicalRecord save(MedicalRecord m);

    MedicalRecord findById(Long id);

    MedicalRecord update(Long id, MedicalRecord m);

    List<MedicalRecord> findByPatientId(Long pid);
}
