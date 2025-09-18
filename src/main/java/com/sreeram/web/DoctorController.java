package com.sreeram.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sreeram.dto.DoctorDto;
import com.sreeram.entity.Doctor;
import com.sreeram.service.IDoctorService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.security.SecuritySchemes;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class DoctorController {
	@Autowired
	private IDoctorService iDoctorService;
	
	
	@SecurityRequirement(name = "BearerAuth")
	@GetMapping("/viewAllDoctors")
	public ResponseEntity<List<Doctor>> getAllDoctors() {
	    List<Doctor> doctors = iDoctorService.getAllDoctors();
	    return ResponseEntity.ok(doctors);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@GetMapping("/findByid")
	public Doctor findByDoctorId(@RequestParam int doctorId) {
		return iDoctorService.findByIds(doctorId);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@PostMapping("/addDoctors/{doctorId}")
	public Doctor addDoctors(@PathVariable int doctorId,@RequestBody DoctorDto doctorDto) {
		
		return iDoctorService.createNewDoctor(doctorId, doctorDto);
		
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@PutMapping("/updatingDoctors/{doctorId}")
	public Doctor updateDoctors(@PathVariable int doctorId, @RequestBody DoctorDto doctorDto) {
		return iDoctorService.updateNewDoctor(doctorId, doctorDto);	
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@DeleteMapping("/deleteDoctorById/{doctorId}")
	public void deleteDoctor(@PathVariable int doctorId) {
		iDoctorService.deleteDoctor(doctorId);
	}
}
