package com.sreeram.exceptions;

public class AppointmentIdAlreadyExists extends RuntimeException{
	public AppointmentIdAlreadyExists(String message) {
		super(message);
	}
}
