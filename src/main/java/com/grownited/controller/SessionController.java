package com.grownited.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.grownited.entity.UserEntity;
import com.grownited.entity.UserEntity.Role;
import com.grownited.entity.UserEntity.Status;
import com.grownited.repository.UserRepository;

@Controller
public class SessionController {

	@Autowired
	UserRepository userRepository;
	
	@GetMapping("/signup")
	public String openSignupPage() {
		return "Signup"; // jsp name
	}
	
	@GetMapping("/login")
	public String openLoginPage() {
		return "Login";
	}
	
	@GetMapping("/forgotpassword")
	public String openForgetPassword() {
		return "ForgotPassword";
	}
	
	@PostMapping("/register")
	public String register(UserEntity userEntity) {
		System.out.println(userEntity.getFirstName());
		System.out.println(userEntity.getLastName());
		
		System.out.println(userEntity.getEmail());
		System.out.println(userEntity.getPassword());
		
		userEntity.setRole(Role.DEVELOPER);
		userEntity.setStatus(Status.ACTIVE);
		userEntity.setCreatedAt(LocalDateTime.now());
		
		//user insert -> UserRepository
		//new -> X
		userRepository.save(userEntity); //users insert -> userId
		
		return "Login";
	}
}
