package com.example.demo2.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo2.dao.UserDAO;
import com.example.demo2.dto.UserDTO;

@Service
public class UserService {

//	@Autowired
//	UserDAO userDAO;
	
	final private UserDAO userDAO;
	
	public UserService(UserDAO userDAO) {
		this.userDAO = userDAO;
	}

	public List<UserDTO> getUserList() {
		return userDAO.getUserList();
	}

	public void setUserInput(UserDTO dto) {
		userDAO.setUserInput(dto);
	}

	public UserDTO getUserMidCheck(String mid) {
		return userDAO.getUserMidCheck(mid);
	}

	public int setUserDelete(int idx) {
		return userDAO.setUserDelete(idx);
	}

	public int setUserUpdate(UserDTO dto) {
		return userDAO.setUserUpdate(dto);
	}
	
	
}
