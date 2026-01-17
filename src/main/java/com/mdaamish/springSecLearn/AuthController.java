package com.mdaamish.springSecLearn;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@RestController
public class AuthController {
	BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
	@Autowired
     JwtService jwtService;
	@Autowired
	AuthenticationManager authenticationManager;
	@Autowired
	UserRepo repo;
	@GetMapping("/")
	public List<Users> getUsers(){
		return repo.findAll();
	}
	@PostMapping("/addmore")
	public void addUser(@RequestBody Users user) {
		user.setPassword(encoder.encode(user.getPassword()));
		repo.save(user);
	}
	@PostMapping("/login")
	public String login(@RequestBody AuthRequest request) {
		Authentication authentication = authenticationManager.authenticate(new 
				UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword())
				);
	
	if(authentication.isAuthenticated()) {
		return jwtService.generateToken(request.getUsername());
	}
	return "Invalid credentials";
	}	
	}
