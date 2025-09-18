package com.sreeram.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sreeram.dto.ErrorResponseDto;
import com.sreeram.exceptions.AppointmentIdAlreadyExists;
import com.sreeram.exceptions.AppointmentsIdNotFound;
import com.sreeram.exceptions.DoctorIDNotFound;
import com.sreeram.exceptions.DoctorIdAlreadyExists;
import com.sreeram.exceptions.PatientAlreadyExists;
import com.sreeram.exceptions.PatientIdNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(exception = AppointmentIdAlreadyExists.class)
	@ResponseStatus(HttpStatus.ALREADY_REPORTED)
	public ErrorResponseDto getAppointmentIdAlreadyExists(AppointmentIdAlreadyExists ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.ALREADY_REPORTED.toString());
	}
	
	
	@ExceptionHandler(exception=AppointmentsIdNotFound.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorResponseDto getAppointmentIdNotFound(AppointmentsIdNotFound ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.NOT_FOUND.toString());
	}
	
	
	@ExceptionHandler(exception=DoctorIdAlreadyExists.class)
	@ResponseStatus(HttpStatus.ALREADY_REPORTED)
	public ErrorResponseDto getDoctorIdAlreadyExists(DoctorIdAlreadyExists ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.ALREADY_REPORTED.toString());
	}
	
	
	@ExceptionHandler(exception=DoctorIDNotFound.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorResponseDto getDoctorIdNotFound(DoctorIDNotFound ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.NOT_FOUND.toString());
	}
	
	
	@ExceptionHandler(exception=PatientAlreadyExists.class)
	@ResponseStatus(HttpStatus.ALREADY_REPORTED)
	public ErrorResponseDto getPatientAlreadyExists(PatientAlreadyExists ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.ALREADY_REPORTED.toString());
	}
	
	
	@ExceptionHandler(exception=PatientIdNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorResponseDto getPatientIdNotFoundException (PatientIdNotFoundException ex) {
		return new ErrorResponseDto(ex.getMessage(), HttpStatus.NOT_FOUND.toString());
	}
}
