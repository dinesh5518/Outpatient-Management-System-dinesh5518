package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repo;

    public AppointmentServiceImpl(AppointmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public Appointment save(Appointment a) {
        return repo.save(a);
    }

    @Override
    public Appointment findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    @Override
    public Appointment update(Long id, Appointment a) {
        a.setId(id);          
        return repo.save(a);
    }

    @Override
    public List<Appointment> findByStatus(String status) {
        return repo.findByStatus(status);
    }
}
