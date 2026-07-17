package com.spring.aiassistant.user;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl {
	
	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private IUserDao iUserDao;
	
	public UserDTO signUpUser(UserDTO userDTO) {
		if (iUserDao.existsByEmail(userDTO.getEmail())) {
			return modelMapper.map(iUserDao.findByEmail(userDTO.getEmail()), UserDTO.class);
		}
		return modelMapper.map(iUserDao.save(modelMapper.map(userDTO, User.class)),UserDTO.class);
	}
	
	public boolean checkUserByEmail(String email) {
		return iUserDao.existsByEmail(email);
	}

}
