package com.hcltech.exceptions;

public class PatientIdNotFoundException extends RuntimeException{

	public PatientIdNotFoundException(String message) {
		super(message);
	}

}
