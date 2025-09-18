package com.sreeram.dto;


public class PatientDto {
	private int patientId;
	private String patientName;
	private String patientNumber;
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getPatientNumber() {
		return patientNumber;
	}
	public void setPatientNumber(String patientNumber) {
		this.patientNumber = patientNumber;
	}
	
	public PatientDto(int patientId, String patientName, String patientNumber) {
		super();
		this.patientId = patientId;
		this.patientName = patientName;
		this.patientNumber = patientNumber;
	}
	
	public PatientDto() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "PatientDto [patientId=" + patientId + ", patientName=" + patientName + ", patientNumber="
				+ patientNumber + "]";
	}
	
	
}
