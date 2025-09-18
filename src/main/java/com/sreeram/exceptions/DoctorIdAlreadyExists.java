package com.sreeram.exceptions;

public class DoctorIdAlreadyExists extends RuntimeException{
	public DoctorIdAlreadyExists(String message) {
		super(message);
	}
}
