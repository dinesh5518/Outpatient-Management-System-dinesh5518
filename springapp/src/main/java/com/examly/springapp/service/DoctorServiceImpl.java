package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repo;

    public DoctorServiceImpl(DoctorRepository repo) {
        this.repo = repo;
    }

    @Override
    public Doctor save(Doctor d) {
        return repo.save(d);
    }

    @Override
    public List<Doctor> findAll() {
        return repo.findAll();
    }

    @Override
    public Doctor findById(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    @Override
    public Doctor update(Long id, Doctor d) {
        d.setId(id);
        return repo.save(d);
    }

    @Override
    public Page<Doctor> findPaginated(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
