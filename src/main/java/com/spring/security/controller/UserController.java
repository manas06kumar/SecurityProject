package com.spring.security.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.security.entity.RefreshToken;
import com.spring.security.entity.Users;
import com.spring.security.repository.UserRepository;
import com.spring.security.request.RefreshTokenRequest;
import com.spring.security.response.JwtResponse;
import com.spring.security.service.JwtService;
import com.spring.security.service.RefreshTokenService;
import com.spring.security.service.UserService;

@RestController
@RequestMapping("/")
public class UserController {
	
	@Autowired
	private  UserRepository userRepository;
	@Autowired
	private  UserService userService;
	@Autowired
	private RefreshTokenService refreshTokenService;
	
	@Autowired
	private  JwtService jwtService;
	

	


	@PostMapping("register")
	public Users register(@RequestBody Users users) {
		//return userRepository.save(users);
		
		return userService.register(users);
		
	}
	
	@PostMapping("login")
	public ResponseEntity<JwtResponse> login(@RequestBody Users users) {
		
		
	
		
		String accessToken = userService.verify(users);
		
		String refreshToken = refreshTokenService.createRefreshToken(users.getUsername()).getRefreshToken();
		
		JwtResponse response = JwtResponse.builder()
				.accessToken(accessToken)
				.refreshToken(refreshToken)
				.build();
		
		
		return ResponseEntity.ok(response);
		/*
		 * Users user = userRepository.findByUsername(users.getUsername());
		 * if(!Objects.isNull(user)) { return "success"; } return "failure";
		 */
	}
	@PostMapping("refresh")
	public ResponseEntity<JwtResponse> refreshToken(@RequestBody RefreshTokenRequest request) {
		RefreshToken refreshToken = refreshTokenService.verifyRefreshToken(request.getRefreshToken());
		
		Users users = refreshToken.getUsers();
		
		String jwtToken = jwtService.generateToken(users);
		
		JwtResponse response = JwtResponse.builder()
				.accessToken(jwtToken)
				.refreshToken(refreshToken.getRefreshToken())
				.build();
		return ResponseEntity.ok(response);
	}
	

}
