package com.hcltech.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.hcltech.dto.DoctorDto;
import com.hcltech.entity.Doctor;

public interface IDoctorService {
	List<Doctor> getAllDoctors();
	Doctor createNewDoctor(int id, DoctorDto doctorDto);
	Doctor updateNewDoctor(int doctorid, DoctorDto doctorDto);
	void deleteDoctor(int doctorId);
	Doctor findByIds(int doctorId);

}
