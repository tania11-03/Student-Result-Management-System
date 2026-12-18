package com.studentresult.student_result_management.service;

import com.studentresult.student_result_management.DTO.LoginRequest;
import com.studentresult.student_result_management.DTO.LoginResponse;
import com.studentresult.student_result_management.entity.User;
import com.studentresult.student_result_management.repository.UserRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    public UserService(UserRepository userRepository,
                    PasswordEncoder passwordEncoder,AuthenticationManager authenticationManager,JWTService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager=authenticationManager;
        this.jwtService=jwtService;
    }

    public User registerUser(User user) {

        if (userRepository.existsByUserName(user.getUserName())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }
    public LoginResponse loginUser(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtService.generateToken(request.getUsername());

        return new LoginResponse(token);
    }

    public User createInitialAdmin() {

        // Check whether an admin already exists
        if (userRepository.existsByRole("ADMIN")) {
            throw new IllegalStateException(
                    "Admin account already exists");
        }

        User admin = new User();

        admin.setUserName("admin");
        admin.setEmail("admin@example.com");
        admin.setPassword("Admin@12345");
        admin.setRole("ADMIN");

        // registerUser() will encrypt the password
        return registerUser(admin);
    }
public User registerTeacher(User user){
        user.setRole("TEACHER");
        return registerUser(user);
}
}
