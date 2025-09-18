package com.sreeram.service;

import java.util.List;

import com.sreeram.dto.AppointmentsDto;
import com.sreeram.entity.Appointments;

public interface IAppointmentsService {
	List<Appointments> getAllAppoints();
	Appointments createAppointments(AppointmentsDto appointmentsDto);
	Appointments updateAppointments(int appointmentId, AppointmentsDto appointmentsDto);
	void deleteById(int appointmentId);
	Appointments findByAppointmentId(int appointmentId);
}
