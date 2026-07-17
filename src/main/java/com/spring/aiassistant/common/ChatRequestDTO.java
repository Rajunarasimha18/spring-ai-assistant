package com.spring.aiassistant.common;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ChatRequestDTO {

	private String email;
	
	private String question;

}
