package com.sreeram.dto;

public class ErrorResponseDto {
	
	private String messages;
	private String responsemessages;
	
	
	public ErrorResponseDto(String messages, String responsemessages) {
		super();
		this.messages = messages;
		this.responsemessages = responsemessages;
	}


	public String getMessages() {
		return messages;
	}


	public void setMessages(String messages) {
		this.messages = messages;
	}


	public String getResponsemessages() {
		return responsemessages;
	}


	public void setResponsemessages(String responsemessages) {
		this.responsemessages = responsemessages;
	}
	
	
	
	
	
	
	

}
