package com.digitaltolk.translationservice.controller;

import com.digitaltolk.translationservice.model.User;
import com.digitaltolk.translationservice.repository.UserRepository;
import com.digitaltolk.translationservice.security.JwtUtil;
import com.digitaltolk.translationservice.util.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder encoder;
    @Autowired
    JwtUtil jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<MessageResponse> authenticateUser(@RequestBody User user) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtUtils.generateToken(userDetails.getUsername());
        MessageResponse messageResponse = new MessageResponse(jwt);
        return new ResponseEntity<>(messageResponse, HttpStatus.OK);

    }

    @PostMapping("/signup")
    public ResponseEntity registerUser(@RequestBody User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
        return new ResponseEntity<>(new MessageResponse("Username is already taken"), HttpStatus.CONFLICT);
        }
        // Create new user's account
        User newUser = new User(
                null,
                user.getUsername(),
                encoder.encode(user.getPassword())
        );
        userRepository.save(newUser);
        return new ResponseEntity<>(new MessageResponse("User registered successfully!"), HttpStatus.CREATED);
    }
}
