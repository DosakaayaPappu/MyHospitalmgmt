package com.hcltech.service;

import java.util.List;

import com.hcltech.dto.PatientDto;
import com.hcltech.entity.Patient;

public interface IPatient {
	List<Patient> getAllPatientDetails();
	Patient createNewRecords(int id, Patient patient);
	Patient updateExistingRecord(int id, PatientDto patientDto);
	void deletePatientRecords(int id);
	Patient findByIds(int patientId);
}
