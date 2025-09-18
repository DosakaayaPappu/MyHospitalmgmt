package com.sreeram.exceptions;

public class PatientIdNotFoundException extends RuntimeException{

	public PatientIdNotFoundException(String message) {
		super(message);
	}

}
