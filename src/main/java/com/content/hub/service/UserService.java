package com.content.hub.service;

import org.springframework.stereotype.Service;

import com.content.hub.repository.User;
import com.content.hub.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User save(User user){
        return userRepository.save(user);
    }
    
}
