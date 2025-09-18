package com.sreeram.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Appointment")
public class Appointments {
	@Id
	@Column(name="appointment_id")
	private int appointmentId;
	
	@ManyToOne
	@JoinColumn(name="doctor_id", referencedColumnName = "doctor_id")
	private Doctor doctor;
	
	@ManyToOne
	@JoinColumn(name="patient_id", referencedColumnName = "patient_id")
	private Patient patient;
	
	@Column(name="date_time")
	private LocalDateTime dateTime;

	public int getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(int appointmentId) {
		this.appointmentId = appointmentId;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	@Override
	public String toString() {
		return "Appointments [appointmentId=" + appointmentId + ", doctor=" + doctor + ", patient=" + patient
				+ ", dateTime=" + dateTime + "]";
	}
	
	

}
