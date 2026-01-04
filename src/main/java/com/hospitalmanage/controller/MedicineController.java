package com.hospitalmanage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalmanage.entity.Medicine;
import com.hospitalmanage.repository.MedicineRepository;

@RestController
@RequestMapping("/api/medicines")
public class MedicineController {

    @Autowired
    private MedicineRepository repo;

    @PostMapping
    public Medicine add(@RequestBody Medicine medicine) {
        return repo.save(medicine);
    }
}

