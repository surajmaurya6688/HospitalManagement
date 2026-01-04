package com.hospitalmanage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospitalmanage.entity.Treatment;
import com.hospitalmanage.repository.TreatmentRepository;

@Service
public class TreatmentService {

    @Autowired
    private TreatmentRepository treatmentRepository;

    public Treatment save(Treatment treatment) {
        return treatmentRepository.save(treatment);
    }
}

