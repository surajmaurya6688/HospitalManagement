package com.hospitalmanage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalmanage.entity.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {}

