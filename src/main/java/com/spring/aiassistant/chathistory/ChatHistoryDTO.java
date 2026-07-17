package com.spring.aiassistant.chathistory;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ChatHistoryDTO {

	private String id;

	private String message;

	private String email;

	private UserType userType;

	private String model;

	private LocalDateTime createdAt;

	public ChatHistoryDTO(String message, String email, UserType userType) {
		super();
		this.message = message;
		this.email = email;
		this.userType = userType;
	}

	public ChatHistoryDTO(String message, String email, UserType userType, String model) {
		super();
		this.message = message;
		this.email = email;
		this.userType = userType;
		this.model = model;
	}

	public ChatHistoryDTO(String id, String message, String email, UserType userType, String model,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.message = message;
		this.email = email;
		this.userType = userType;
		this.model = model;
		this.createdAt = createdAt;
	}

	public ChatHistoryDTO() {
		super();
	}

}
