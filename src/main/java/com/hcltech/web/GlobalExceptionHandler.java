package com.hcltech.web;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hcltech.dto.ErrorResponseDto;
import com.hcltech.exceptions.AppointmentIdAlreadyExists;
import com.hcltech.exceptions.AppointmentsIdNotFound;
import com.hcltech.exceptions.DoctorIDNotFound;
import com.hcltech.exceptions.DoctorIdAlreadyExists;
import com.hcltech.exceptions.PatientAlreadyExists;
import com.hcltech.exceptions.PatientIdNotFoundException;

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
