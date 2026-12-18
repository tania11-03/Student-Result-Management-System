package com.studentresult.student_result_management.controller;

import com.studentresult.student_result_management.DTO.LoginRequest;
import com.studentresult.student_result_management.DTO.LoginResponse;
import com.studentresult.student_result_management.DTO.UserResponse;
import com.studentresult.student_result_management.entity.User;
import com.studentresult.student_result_management.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping("/register")
    public UserResponse registerUser(@RequestBody User user){
        user.setRole("STUDENT");
   User savedUser=userService.registerUser(user);
   UserResponse response=new UserResponse();
   response.setId(savedUser.getId());
   response.setUsername(savedUser.getUserName());
   response.setEmail(savedUser.getEmail());
   response.setRole(savedUser.getRole());
   return response;
    }
    @PostMapping("/login")
    public LoginResponse loginUser(@RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }


    @PostMapping("/setup-admin")
    public String setupAdmin() {

        userService.createInitialAdmin();

        return "Admin account created successfully";
    }

    @PostMapping("/register-teacher")
    public UserResponse registerTeacher(@RequestBody User user) {

        User savedUser = userService.registerTeacher(user);

        UserResponse response = new UserResponse();

        response.setId(savedUser.getId());
        response.setUsername(savedUser.getUserName());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole());

        return response;
    }
}
