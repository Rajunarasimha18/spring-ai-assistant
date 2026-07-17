package com.spring.aiassistant.common;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ChatResponseDTO {

	private String email;
	
	private String question;
	
	private String answer;
	
	private String model;
	
	private LocalDateTime responseAt;	
	
}
