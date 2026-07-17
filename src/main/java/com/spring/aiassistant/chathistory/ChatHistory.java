package com.spring.aiassistant.chathistory;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Data
@Document(collection="chat_history")
public class ChatHistory implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	private String id;
	
	@Field("message")
	private String message;
	
	@Field("email")
	private String email;
	
	@Field("user_type")
	private UserType userType;
	
	@Field("model")
	private String model;
	
	@Field("created_at")
	private LocalDateTime createdAt;
}
