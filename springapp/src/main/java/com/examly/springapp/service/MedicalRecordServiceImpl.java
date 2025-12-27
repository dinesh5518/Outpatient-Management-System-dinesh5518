package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository repo;

    public MedicalRecordServiceImpl(MedicalRecordRepository repo) {
        this.repo = repo;
    }

    @Override
    public MedicalRecord save(MedicalRecord m) {
        return repo.save(m);
    }

    @Override
    public MedicalRecord findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
    }

    @Override
    public MedicalRecord update(Long id, MedicalRecord m) {
        m.setId(id); 
        return repo.save(m);
    }

    @Override
    public List<MedicalRecord> findByPatientId(Long pid) {
        return repo.findByPatientId(pid);
    }
}
