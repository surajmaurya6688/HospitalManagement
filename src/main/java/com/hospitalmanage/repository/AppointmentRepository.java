package com.hospitalmanage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalmanage.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}

