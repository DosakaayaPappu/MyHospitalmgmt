package com.sreeram.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.sreeram.dto.DoctorDto;
import com.sreeram.entity.Doctor;

public interface IDoctorService {
	List<Doctor> getAllDoctors();
	Doctor createNewDoctor(int id, DoctorDto doctorDto);
	Doctor updateNewDoctor(int doctorid, DoctorDto doctorDto);
	void deleteDoctor(int doctorId);
	Doctor findByIds(int doctorId);

}
