package com.hcltech.exceptions;

public class DoctorIDNotFound extends RuntimeException{
	public DoctorIDNotFound(String message) {
		super(message);
	}
}
