package com.ecommerce.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.ecommerce.globle.GlobalData;
import com.ecommerce.model.Role;
import com.ecommerce.model.User;
import com.ecommerce.repository.RoleRepository;
import com.ecommerce.repository.UserRepository;


@Controller
public class LoginController {
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	RoleRepository roleRepository;
	
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	@GetMapping("/login") 
	public String login() {
		GlobalData.cart.clear();
		return "login";
	}
	
	@GetMapping("/register")
	public String registerGet(Model model) {

	    model.addAttribute("user", new User());

	    return "register";
	}
	

	@PostMapping("/register")
	public String registerPost(@ModelAttribute("user") User user) {

	    System.out.println("Email = " + user.getEmail());

	    String password = user.getPasswored();
	    user.setPasswored(passwordEncoder.encode(password));

	    Role role = roleRepository.findById(1)
	            .orElseThrow(() -> new RuntimeException("ROLE_USER NOT FOUND"));

	    List<Role> roles = new ArrayList<>();
	    roles.add(role);

	    user.setRoles(roles);

	    System.out.println("Saving user...");

	    userRepository.save(user);

	    System.out.println("User Saved Successfully");

	    return "redirect:/login";
	}

}