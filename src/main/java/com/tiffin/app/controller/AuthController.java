package com.tiffin.app.controller;

import lombok.*;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.tiffin.app.model.AppUser;
import com.tiffin.app.repository.UserRepository;
import com.tiffin.app.config.JwtUtil;
import com.tiffin.app.dto.LoginRequest;
import com.tiffin.app.dto.LoginResponseDTO;
import com.tiffin.app.dto.RegisterResponseDTO;

@RestController
@CrossOrigin(origins ="*")
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/hello")
    public String hello() {
        return "JWT Working Successfully ";
    }

    @PostMapping("/register")
    public Object register(@RequestBody AppUser user) {
    	 if(userRepository.findByEmail(user.getEmail()).isPresent()){
    	        return "Email already registered";
    	    }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        AppUser savedUser = userRepository.save(user);
        RegisterResponseDTO response = new RegisterResponseDTO();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setPhone(savedUser.getPhone());
        response.setEmail(savedUser.getEmail());
        return response;
    }


    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequest user) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getEmail(),
                        user.getPassword()
                )
        );
        
        AppUser dbUser = userRepository
                .findByEmail(user.getEmail())
                .orElseThrow();

        String token = jwtUtil.generateToken(user.getEmail());

        return new LoginResponseDTO(
                dbUser.getId(),
                dbUser.getName(),
                dbUser.getEmail(),
                dbUser.getPhone(),
                token
        );
    }
}
