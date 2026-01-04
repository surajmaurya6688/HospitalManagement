package com.hospitalmanage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalmanage.entity.Patient;

public interface PatientReposiroty extends JpaRepository<Patient, Long> {}

