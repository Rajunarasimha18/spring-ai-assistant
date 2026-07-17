package com.spring.aiassistant.chathistory;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.aiassistant.common.ChatRequestDTO;
import com.spring.aiassistant.common.ChatResponseDTO;
import com.spring.aiassistant.exception.CommonException;
import com.spring.aiassistant.user.UserDTO;
import com.spring.aiassistant.user.UserServiceImpl;

import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/ai-assistant")
@CrossOrigin(origins = "http://localhost:5173")
public class AiAssistantController {

	@Autowired
	private ChatHistoryServiceImpl chatService;

	@Autowired
	private UserServiceImpl userService;

	@Autowired
	private AiServiceImpl aiService;

	@Value("${ai-assistant-model}")
	private String aiAssistantModel;

	@PostConstruct
	public void init() {
		// System.out.println("AI Model Name From properties file : " + aiAssistantModel);
	}

	@PostMapping("/ask")
	public ChatResponseDTO askAI(@RequestBody ChatRequestDTO requestDTO) {

		if (requestDTO.getQuestion() == null || requestDTO.getQuestion().isBlank()) {
			throw new CommonException("error", "Question must not be empty!");
		}
		
		if (!userService.checkUserByEmail(requestDTO.getEmail())) {
			throw new CommonException("error", "Please signup first!");
		}

		// save question
		chatService.saveUserChat(new ChatHistoryDTO(requestDTO.getQuestion(), requestDTO.getEmail(), UserType.USER));

		//answer from groq-ai
		String answer = aiService.askAi(requestDTO.getQuestion());

		// save answer
		chatService.saveUserChat(new ChatHistoryDTO(answer, requestDTO.getEmail(), UserType.BOT, aiAssistantModel));

		ChatResponseDTO response = new ChatResponseDTO();

		response.setEmail(requestDTO.getEmail());
		response.setQuestion(requestDTO.getQuestion());
		response.setAnswer(answer);
		response.setModel(aiAssistantModel);
		response.setResponseAt(LocalDateTime.now());

		return response;
	}

	@PostMapping("/sign-up")
	public UserDTO signUpUser(@RequestBody UserDTO userDTO) {
		return userService.signUpUser(userDTO);
	}

	@GetMapping("/get-chat-history/{email}")
	public List<ChatHistoryDTO> getChatHistoryByEmail(@PathVariable String email) {
		return chatService.getChatHistoryByEmail(email);
	}
}
