package com.sreeram.exceptions;

public class PatientAlreadyExists extends RuntimeException{
	public PatientAlreadyExists(String message) {
		super(message);
	}
}
