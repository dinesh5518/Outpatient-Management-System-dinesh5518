package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Doctor;

public interface DoctorService {

    Doctor save(Doctor d);

    List<Doctor> findAll();

    Doctor findById(Long id);

    Doctor update(Long id, Doctor d);

    Page<Doctor> findPaginated(int page, int size);
}
