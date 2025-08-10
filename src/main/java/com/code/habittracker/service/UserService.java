package com.code.habittracker.service;

import com.code.habittracker.entity.User;
import com.code.habittracker.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public void saveUser(User user)
    {
        userRepository.save(user);
    }

    public List<User> getAllUsers()
    {
        return  userRepository.findAll();
    }

    public List<User> findUsersByName(String name)
    {
        return userRepository.findByNameContaining(name);
    }
}

