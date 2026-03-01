package com.example.demo;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    
    @PostMapping("/register")
    public UserResponseDto registerUser(
            @Valid @RequestBody UserRequestDTO dto) {
    	return userService.createUser(dto);

    }

  
    @GetMapping("/hello")
    public String hello() {
        return "User API is working";
    }
}
