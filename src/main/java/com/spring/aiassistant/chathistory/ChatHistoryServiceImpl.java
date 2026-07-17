package com.spring.aiassistant.chathistory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatHistoryServiceImpl {
	
	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private IChatHistoryDao iChatHistoryDao;
	
	public void saveUserChat(ChatHistoryDTO chatHistoryDTO) {
		chatHistoryDTO.setCreatedAt(LocalDateTime.now());
//		System.out.println("model Mapper"+modelMapper.map(chatHistoryDTO, ChatHistory.class));
		iChatHistoryDao.save(modelMapper.map(chatHistoryDTO, ChatHistory.class));	
	}

	public List<ChatHistoryDTO> getChatHistoryByEmail(String email) {
		List<ChatHistory> categories = iChatHistoryDao.getChatHistoryByEmail(email);
		return categories.stream().map(cat -> modelMapper.map(cat, ChatHistoryDTO.class))
				.collect(Collectors.toList());		
	}

}
