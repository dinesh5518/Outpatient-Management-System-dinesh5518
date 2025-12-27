package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Appointment;

public interface AppointmentService {

    Appointment save(Appointment a);

    Appointment findById(Long id);

    Appointment update(Long id, Appointment a);

    List<Appointment> findByStatus(String status);
}
