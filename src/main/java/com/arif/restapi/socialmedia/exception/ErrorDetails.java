package com.arif.restapi.socialmedia.exception;

import java.time.LocalDateTime;

public class ErrorDetails {
	
	private LocalDateTime timespan;
	private String message;
	private String Details;
	
	public ErrorDetails(LocalDateTime timespan, String message, String details) {
		super();
		this.timespan = timespan;
		this.message = message;
		Details = details;
	}
	
	public LocalDateTime getTimespan() {
		return timespan;
	}
	public String getMessage() {
		return message;
	}
	public String getDetails() {
		return Details;
	}
	
	

}
