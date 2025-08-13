package com.springboot.thymeleaf.service;

import java.util.List;

import com.springboot.thymeleaf.model.User;

public interface UserService {
	
    void saveUser(User user);
    
    List<User> getAllUsers();
}

