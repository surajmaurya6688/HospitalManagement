package com.hospitalmanage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospitalmanage.entity.Appointment;
import com.hospitalmanage.repository.AppointmentRepository;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
	@Autowired
	private AppointmentRepository repo;

    @PostMapping("/book")
    public Appointment book(@RequestBody Appointment appointment) {
        return repo.save(appointment);
    }
}


