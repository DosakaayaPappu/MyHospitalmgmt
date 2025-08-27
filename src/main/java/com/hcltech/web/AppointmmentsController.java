package com.hcltech.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.hcltech.dto.AppointmentsDto;
import com.hcltech.entity.Appointments;
import com.hcltech.service.IAppointmentsService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AppointmmentsController {
	@Autowired
	private IAppointmentsService iAppointmentService;
	
	
	@SecurityRequirement(name = "BearerAuth")
	@GetMapping("/viewAllAppointments")
	public List<Appointments> getAlltheAppointments() {
		return iAppointmentService.getAllAppoints();
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@GetMapping("/findByAppointmentsId/{appointmentId}")
	public Appointments findByAppId(@PathVariable int appointmentId) {
		return iAppointmentService.findByAppointmentId(appointmentId);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@PostMapping("/createNewAppointment")
	public Appointments createNewAppointments(@RequestBody AppointmentsDto appointmentsDto) {
		return iAppointmentService.createAppointments(appointmentsDto);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@PutMapping("/updatingAppointments/{appointmentId}")
	public Appointments updatingAppointments(@PathVariable int appointmentId, @RequestBody AppointmentsDto appointmentsDto) {
		return iAppointmentService.updateAppointments(appointmentId, appointmentsDto);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@DeleteMapping("/deleteAppointments/{appointmentId}")
	public void deleteAppointmentsById(@PathVariable int appointmentId) {
		 iAppointmentService.deleteById(appointmentId);
	}
	
}
