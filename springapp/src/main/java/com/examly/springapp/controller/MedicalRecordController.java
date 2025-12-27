package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.service.MedicalRecordService;

@RestController
@RequestMapping("/medicalrecords")
public class MedicalRecordController {

    private final MedicalRecordService service;

    public MedicalRecordController(MedicalRecordService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MedicalRecord> add(@RequestBody MedicalRecord m) {
        return new ResponseEntity<>(service.save(m), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord> update(
            @PathVariable Long id,
            @RequestBody MedicalRecord m) {
        return ResponseEntity.ok(service.update(id, m));
    }

    @GetMapping("/patient/{pid}")
    public ResponseEntity<Object> getByPatient(@PathVariable Long pid) {

        List<MedicalRecord> list = service.findByPatientId(pid);

        if (list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No medical records found");
        }
        return ResponseEntity.ok(list);
    }
}
