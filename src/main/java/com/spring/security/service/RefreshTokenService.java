package com.spring.security.service;

import java.time.Instant;
import java.util.UUID;
import com.spring.security.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.security.entity.RefreshToken;
import com.spring.security.repository.RefreshTokenRepository;

@Service
public class RefreshTokenService {

	@Autowired
    private  UserRepository userRepository;
	
	
	private String refreshTokenDurationMs = "360000"; // 1 day
	@Autowired
	private RefreshTokenRepository refreshTokenRepository;

 
	
	public RefreshToken createRefreshToken(String userName) {
		
		if(!userRepository.existsByUsername(userName)) {
			throw new RuntimeException("User not found");
		}
		
		if(refreshTokenRepository.findByRefreshToken(userName).isPresent()) {
			throw new RuntimeException("Refresh Token already present");
		}
		
		RefreshToken refreshToken = RefreshToken.builder().refreshToken(UUID.randomUUID().toString())
		.expiryDate(Instant.now().plusMillis(Long.parseLong(refreshTokenDurationMs)))
		.users(userRepository.findByUsername(userName)).build();
		
		refreshToken = refreshTokenRepository.save(refreshToken);
		
		return refreshToken;
		
	}
	  
	public RefreshToken verifyRefreshToken(String token) {
		
		RefreshToken refreshTokenOb = refreshTokenRepository.findByRefreshToken(token).orElseThrow(()-> new RuntimeException("Invalid refresh Token"));
	
		if(refreshTokenOb.getExpiryDate().isBefore(Instant.now())) {
			
			refreshTokenRepository.delete(refreshTokenOb);
			throw new RuntimeException("Refresh token was expired. Please make a new signin request");
			
		}
		return refreshTokenOb;
	}

}
