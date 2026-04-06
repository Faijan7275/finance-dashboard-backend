package com.assignment.financedashboard.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.assignment.financedashboard.model.User;
import com.assignment.financedashboard.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		User user=userRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found."));
		
		SimpleGrantedAuthority authority=new SimpleGrantedAuthority("ROLE_"+user.getRole());
		
		return new org.springframework.security.core.userdetails.User(user.getEmail(),user.getPassword(),List.of(authority));
	}

}
