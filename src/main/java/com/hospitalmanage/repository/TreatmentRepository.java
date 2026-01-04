package com.hospitalmanage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalmanage.entity.Treatment;

public interface TreatmentRepository extends JpaRepository<Treatment, Long>{

}
