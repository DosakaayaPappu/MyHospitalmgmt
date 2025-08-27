package com.hcltech.exceptions;

public class DoctorIdAlreadyExists extends RuntimeException{
	public DoctorIdAlreadyExists(String message) {
		super(message);
	}
}
