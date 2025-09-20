package com.spring.security.service;

import java.util.UUID;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.spring.security.entity.Users;
import com.spring.security.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;
	
	private final BCryptPasswordEncoder bCryptPasswordEncoder;
	
	private AuthenticationManager authenticationManager;
	
	private final JwtService jwtService;
	

	
	public UserService(UserRepository userRepository, BCryptPasswordEncoder bCryptPasswordEncoder,
			AuthenticationManager authenticationManager, JwtService jwtService) {
		super();
		this.userRepository = userRepository;
		this.bCryptPasswordEncoder = bCryptPasswordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}

	public Users register(Users users) {
		users.setPassword(bCryptPasswordEncoder.encode(users.getPassword()));
		return userRepository.save(users);
	}
	
	public String verify(Users users) {
		Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(users.getUsername(), users.getPassword()));
		if(authenticate.isAuthenticated())
		{
			return jwtService.generateToken(users);
		}
		return "Failed";
}



	
	
}
