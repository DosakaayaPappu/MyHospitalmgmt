package com.sreeram.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sreeram.dao.PatientRepo;
import com.sreeram.dto.PatientDto;
import com.sreeram.entity.Patient;
import com.sreeram.exceptions.PatientAlreadyExists;
import com.sreeram.exceptions.PatientIdNotFoundException;

@Service
public class PatientImpl implements IPatient{

	@Autowired
	private PatientRepo patientRepo;
	
	
	@Override
	public List<Patient> getAllPatientDetails() {
		return patientRepo.findAll();
	}


	@Override
	public Patient createNewRecords(int id, Patient patient) {
		Optional<Patient> opt = patientRepo.findById(id);
		if(opt.isPresent())
			throw new PatientAlreadyExists("Emp is already Found");
		
		return patientRepo.save(patient);
	}


	@Override
	public Patient updateExistingRecord(int id, PatientDto patientDto) {
		Optional<Patient> opt = patientRepo.findById(id);
		if(opt.isEmpty())
			throw new PatientIdNotFoundException("he is not there");
		Patient pat = opt.get();
		pat.setPatientName(patientDto.getPatientName());
		pat.setPatientNumber(patientDto.getPatientNumber());
		return patientRepo.save(pat); 
	}
	

	@Override
	public void deletePatientRecords(int id) {
		if(patientRepo.findById(id).isEmpty())
			throw new PatientIdNotFoundException("patient not found");
		patientRepo.deleteById(id);
	}


	@Override
	public Patient findByIds(int patientId) {
		Optional<Patient> opt = patientRepo.findById(patientId);
		if(opt.isEmpty()) {
			throw new PatientIdNotFoundException("Patient is not Found");
		}
		return opt.get();
	}


	


	








	
}
