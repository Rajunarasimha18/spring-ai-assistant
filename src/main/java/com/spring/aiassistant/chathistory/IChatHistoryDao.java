package com.spring.aiassistant.chathistory;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface IChatHistoryDao extends MongoRepository<ChatHistory,String>{

	@Query(value="{ 'email': ?0 }", sort = "{ 'created_at': -1 }")
	List<ChatHistory> getChatHistoryByEmail(String email);

}
