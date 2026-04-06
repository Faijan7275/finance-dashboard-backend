package com.assignment.financedashboard.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody AuthRequest request){
		
		UsernamePasswordAuthenticationToken authToken=
				new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword());
		try {
		    authManager.authenticate(authToken);
		} catch (BadCredentialsException e) {
		    throw new RuntimeException("Invalid username or password");
		}

		
		UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
		String token = jwtService.generateToken(userDetails);
		
		return new AuthResponse(token);
		
	}

}
