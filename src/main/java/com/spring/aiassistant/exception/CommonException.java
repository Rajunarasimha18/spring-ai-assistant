package com.spring.aiassistant.exception;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({
    "stackTrace",
    "cause",
    "suppressed",
    "localizedMessage"
})
public class CommonException extends RuntimeException {
	private static final long serialVersionUID = -737854953067276230L;
	private String error;
	private String message;
	private long timestamp;

	// Constructor
	public CommonException(String error, String message) {
		this.error = error;
		this.message = message;
		this.timestamp = System.currentTimeMillis();
	}
	
	public CommonException(String message) {
		super(message);
	}

	// Getters
	public String getError() {
		return error;
	}

	public String getMessage() {
		return message;
	}

	public long getTimestamp() {
		return timestamp;
	}

	// Setters (optional)
	public void setError(String error) {
		this.error = error;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
