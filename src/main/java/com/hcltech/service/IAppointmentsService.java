package com.hcltech.service;

import java.util.List;

import com.hcltech.dto.AppointmentsDto;
import com.hcltech.entity.Appointments;

public interface IAppointmentsService {
	List<Appointments> getAllAppoints();
	Appointments createAppointments(AppointmentsDto appointmentsDto);
	Appointments updateAppointments(int appointmentId, AppointmentsDto appointmentsDto);
	void deleteById(int appointmentId);
	Appointments findByAppointmentId(int appointmentId);
}
