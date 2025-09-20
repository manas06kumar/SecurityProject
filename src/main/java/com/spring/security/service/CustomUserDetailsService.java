package com.spring.security.service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.spring.security.entity.Users;
import com.spring.security.repository.UserRepository;

@Component
public class CustomUserDetailsService  implements UserDetailsService{
	
	private final UserRepository userRepository;
	
	public CustomUserDetailsService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users users = userRepository.findByUsername(username);
		if(Objects.isNull(users)) {
			System.out.println("User not available");
			throw new UsernameNotFoundException("User not Found");
		}
		return new CustomUserDetails(users);
	}

}
