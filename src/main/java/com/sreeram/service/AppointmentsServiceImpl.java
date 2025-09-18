package com.sreeram.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sreeram.dao.AppointmentsRepo;
import com.sreeram.dao.DoctorRepo;
import com.sreeram.dao.PatientRepo;
import com.sreeram.dto.AppointmentsDto;
import com.sreeram.entity.Appointments;
import com.sreeram.entity.Doctor;
import com.sreeram.entity.Patient;
import com.sreeram.exceptions.AppointmentIdAlreadyExists;
import com.sreeram.exceptions.AppointmentsIdNotFound;
import com.sreeram.exceptions.DoctorIDNotFound;
import com.sreeram.exceptions.PatientIdNotFoundException;


@Service
public class AppointmentsServiceImpl implements IAppointmentsService{

	@Autowired
	private AppointmentsRepo appointmentRepo;
	
	@Autowired
	private PatientRepo patientRepo;
	
	@Autowired
	private DoctorRepo doctorRepo;
	
	@Override
	public List<Appointments> getAllAppoints() {
		return appointmentRepo.findAll();
	}

	@Override
	public Appointments createAppointments(AppointmentsDto appointmentsDto) {
	   
	    Optional<Appointments> opt = appointmentRepo.findById(appointmentsDto.getAppointmentId());
	    if (opt.isPresent()) {
	        throw new AppointmentIdAlreadyExists("Appointment Id already exists");
	    }
	    else {
	    Patient pat = patientRepo.findById(appointmentsDto.getPatientId()).orElseThrow(()->new PatientIdNotFoundException("Patient Id not found"));
	           

	    Doctor doc = doctorRepo.findById(appointmentsDto.getDoctorId()).orElseThrow(()->new DoctorIDNotFound("Doctor Id not found"));
	            
	    
	    
 	    Appointments appoi = new Appointments();
 	   appoi.setAppointmentId(appointmentsDto.getAppointmentId());
 	  appoi.setPatient(pat);
 	  	appoi.setDoctor(doc);
 	 	appoi.setDateTime(appointmentsDto.getDatetime());

	    return appointmentRepo.save(appoi);
	    }
	}

	@Override
	public Appointments updateAppointments(int appointmentId, AppointmentsDto appointmentsDto) {
		Optional<Appointments> app = appointmentRepo.findById(appointmentId);
		if(app.isPresent()) {
			Appointments appoint = app.get();
			Optional<Patient> patient = patientRepo.findById(appointmentsDto.getPatientId());
			if(patient.isPresent()) {
				appoint.setPatient(patient.get());
			}
			else {
				throw new PatientIdNotFoundException("Patient id is not found");
			}
			Optional<Doctor> doctor = doctorRepo.findById(appointmentsDto.getDoctorId());
			if(doctor.isPresent()) {
				appoint.setDoctor(doctor.get());
			}
			else {
				throw new DoctorIDNotFound("Doctor id is not found");
			}
			appoint.setDateTime(appointmentsDto.getDatetime());
			return appointmentRepo.save(appoint);
		}
		else {
			throw new AppointmentsIdNotFound("Appointment Id is not found");
		}
		
		
		
	
	}

	@Override
	public void deleteById(int appointmentId) {
		Optional<Appointments> opt = appointmentRepo.findById(appointmentId);
		if(opt.isPresent()) {
			 appointmentRepo.deleteById(appointmentId);
		}
		else {
			throw new AppointmentsIdNotFound("Appointment Id is Not Found");
		}
	}

	@Override
	public Appointments findByAppointmentId(int appointmentId) {
		Optional<Appointments> opt = appointmentRepo.findById(appointmentId);
		if(opt.isEmpty()) {
			throw new AppointmentsIdNotFound("Appointment Id is not Found");
		}
		return opt.get();
	}




}
