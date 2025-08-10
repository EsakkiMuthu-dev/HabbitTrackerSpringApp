package com.code.habittracker.controller;

import com.code.habittracker.entity.User;
import com.code.habittracker.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users")
    public List<User> getUsers()
    {
        return userService.getAllUsers();
    }

    @GetMapping("/users/search")
    public List<User> getUser(@RequestParam String name)
    {
        return  userService.findUsersByName(name);
    }

    @PostMapping("/users")
    public  String saveUser(@RequestBody User user)
    {
        userService.saveUser(user);
        return "User "+ user.getName() +" Saved Successfully";
    }



}
