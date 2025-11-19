package com.event.SpringEventWithJwt.Service;




	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.security.core.authority.SimpleGrantedAuthority;
	import org.springframework.security.core.userdetails.UserDetails;
	import org.springframework.security.core.userdetails.UserDetailsService;
	import org.springframework.security.core.userdetails.UsernameNotFoundException;
	import org.springframework.stereotype.Service;

import com.event.SpringEventWithJwt.Entity.User;
import com.event.SpringEventWithJwt.Repository.UserRepository;

import java.util.Collections;
	import java.util.Optional;

	@Service
	public class CustomUserDetailsService implements UserDetailsService {

	    @Autowired
	    private UserRepository userRepository;

	    private static final String ADMIN_USERNAME = "Annie";
	    private static final String ADMIN_PASSWORD = "$2a$10$8YOPuhvjCT0f/yCwa6y0i.YTZPv8EjCMNYMN7NXqVyv6v2ImdBDQK";
	    private static final String ADMIN_ROLE = "ROLE_ADMIN";

	    @Override
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

	        if (ADMIN_USERNAME.equals(username)) {
	            return new org.springframework.security.core.userdetails.User(
	                    ADMIN_USERNAME,
	                    ADMIN_PASSWORD,
	                    Collections.singleton(new SimpleGrantedAuthority(ADMIN_ROLE))
	            );
	        }

	        Optional<User> optionalUser = userRepository.findByUsername(username);

	        if (optionalUser.isPresent()) {
	            User user = optionalUser.get();
	            String role = user.getRole().startsWith("ROLE_") ? user.getRole() : "ROLE_" + user.getRole();
	            return new org.springframework.security.core.userdetails.User(
	                    user.getUsername(),
	                    user.getPassword(),
	                    Collections.singleton(new SimpleGrantedAuthority(role))
	            );
	        }

	        throw new UsernameNotFoundException("User not found: " + username);
	    }

	}



