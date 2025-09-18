package com.sreeram.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sreeram.dao.DoctorRepo;
import com.sreeram.dto.DoctorDto;
import com.sreeram.entity.Doctor;
import com.sreeram.exceptions.DoctorIDNotFound;
import com.sreeram.exceptions.DoctorIdAlreadyExists;

@Service
public class DoctorServiceImpl implements IDoctorService{

	@Autowired
	private DoctorRepo doctorRepo;
	
	
	@Override
	public List<Doctor> getAllDoctors() {
		return doctorRepo.findAll();
	}


	@Override
	public Doctor createNewDoctor(int id, DoctorDto doctorDto) {
		Optional<Doctor> opt = doctorRepo.findById(id);
		if(opt.isPresent()) {
			throw new DoctorIdAlreadyExists("Doctor Id is Already Exists");
		}
		Doctor doc = new Doctor();
		doc.setDoctorId(doctorDto.getDoctorId());
		doc.setDoctorName(doctorDto.getDoctorName());
		doc.setSpecialization(doctorDto.getSpecialization());
		return doctorRepo.save(doc);
	}


	@Override
	public Doctor updateNewDoctor(int doctorid, DoctorDto doctorDto) {
		Optional<Doctor> opt = doctorRepo.findById(doctorid);
		if(opt.isEmpty()) {
			throw new DoctorIDNotFound("Doctor ID is Not Found");
		}
		Doctor doc = opt.get();
		doc.setDoctorName(doctorDto.getDoctorName());
		doc.setSpecialization(doctorDto.getSpecialization());
		return doctorRepo.save(doc);
	}


	@Override
	public void deleteDoctor(int doctorId) {
		Optional<Doctor> opt = doctorRepo.findById(doctorId);
		if(opt.isPresent()) {
			doctorRepo.deleteById(doctorId);
		}
		else {
			throw new DoctorIDNotFound("Doctor id is not found");
		}
	}


	@Override
	public Doctor findByIds(int doctorId) {
		Optional<Doctor> opt = doctorRepo.findById(doctorId);
		if(opt.isEmpty()) {
			throw new DoctorIDNotFound("Doctor Id is not Found");
		}
		return opt.get();
	}
	
	
	
	
}
