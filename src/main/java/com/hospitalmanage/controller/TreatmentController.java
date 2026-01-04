package com.hospitalmanage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalmanage.entity.Treatment;
import com.hospitalmanage.repository.TreatmentRepository;

@RestController
@RequestMapping("/api/treatments")
public class TreatmentController {

    @Autowired
    private TreatmentRepository repo;

    @PostMapping
    public Treatment add(@RequestBody Treatment treatment) {
        return repo.save(treatment);
    }
}

