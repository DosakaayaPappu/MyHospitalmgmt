package com.hcltech.exceptions;

public class AppointmentsIdNotFound extends RuntimeException{
	public AppointmentsIdNotFound(String message) {
		super(message);
	}
}
