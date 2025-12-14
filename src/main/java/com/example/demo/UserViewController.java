package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class UserViewController {

	private final UserRepository userRepository;
	
	public UserViewController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@GetMapping("/users")
	public String users(org.springframework.ui.Model model) {
		model.addAttribute("users", userRepository.findAll());
		return "users";
	}
	
}
