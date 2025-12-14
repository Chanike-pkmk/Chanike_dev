package com.example.demo;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	private final UserRepository userRepository;
		
	public UserController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@GetMapping("/add")
	public String addUser() {
		UserEntity userwEntity = new UserEntity();
		userwEntity.setName("ジロウ");
		userRepository.save(userwEntity);
		return "saved";
	}
}
