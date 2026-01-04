package com.hospitalmanage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalmanage.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

}
