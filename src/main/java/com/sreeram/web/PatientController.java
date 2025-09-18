package com.sreeram.web;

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
import org.springframework.web.bind.annotation.RestController;

import com.sreeram.dto.PatientDto;
import com.sreeram.entity.Patient;
import com.sreeram.service.IPatient;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;


@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class PatientController {
	
	@Autowired
	private IPatient iPatient;
	
	
	@SecurityRequirement(name = "BearerAuth")
	@GetMapping("/viewAllPatients")
	public List<Patient> getAllEmployees(){
		return iPatient.getAllPatientDetails();
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@GetMapping("/findByID/{patientId}")
	public Patient findByiD(@PathVariable int patientId) {
		return iPatient.findByIds(patientId);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@PostMapping("/createNewRecord/{patientId}")
	public Patient createNewRecords(@PathVariable int patientId, @RequestBody PatientDto patientDto) {
		Patient pat = new Patient();
		pat.setPatientId(patientDto.getPatientId());
		pat.setPatientName(patientDto.getPatientName());
		pat.setPatientNumber(patientDto.getPatientNumber());
		return iPatient.createNewRecords(patientId, pat);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@PutMapping("/updateRecord/{patientId}")
	public Patient updateExistingRecord(@PathVariable int patientId, @RequestBody PatientDto patientDto) {
	    return iPatient.updateExistingRecord(patientId, patientDto);
	}
	
	
	@SecurityRequirement(name = "BearerAuth")
	@DeleteMapping("/deletePatient/{patientId}")
	public void deltetePatient(@PathVariable int patientId) {
		 iPatient.deletePatientRecords(patientId);
		
	}


}
