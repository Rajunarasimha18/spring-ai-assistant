package com.spring.aiassistant.user;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserDao extends MongoRepository<User,String>{

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
}
