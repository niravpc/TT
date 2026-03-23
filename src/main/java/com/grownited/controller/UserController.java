package com.grownited.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.grownited.entity.UserEntity;
import com.grownited.repository.UserRepository;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

	@Autowired
	UserRepository userRepository;

	
	
	@GetMapping("/userList")
	public String userList(Model model) {

		List<UserEntity> allUser = userRepository.findAll();
		model.addAttribute("userList", allUser);
		return "UserList";
	}

	@GetMapping("/viewUser")
	public String viewUser(Integer userId,Model model) {
		// read userId
		// select * from users where userId = rock?
		Optional<UserEntity> opUser = userRepository.findById(userId);// Optional

		if (opUser.isEmpty()) {
			// error message set
			// list redirect
			return "";
		} else {
			
			UserEntity userEntity = opUser.get();
			model.addAttribute("user",userEntity);
			return "ViewUser";
		}

	}

}
