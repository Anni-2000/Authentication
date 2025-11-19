package com.event.SpringEventWithJwt.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.event.SpringEventWithJwt.Entity.User;
import com.event.SpringEventWithJwt.Repository.UserRepository;
import com.event.SpringEventWithJwt.Request.UserRequest;



@Service
public class UserService {
	 @Autowired
	    private UserRepository userRepository;

	    @Autowired
	    private PasswordEncoder passwordEncoder;



	    public UserRequest register(UserRequest userModel) {
	        if (userRepository.existsByUsername(userModel.getUsername())) {
	            throw new RuntimeException("Username already exists: " + userModel.getUsername());
	        }

	        User user = new User();
	        user.setName(userModel.getName());
	        user.setUsername(userModel.getUsername());
	        user.setEmail(userModel.getEmail());
	        user.setAddress(userModel.getAddress());

	        user.setPassword(passwordEncoder.encode(userModel.getPassword()));

	        user.setCompany(userModel.getCompany());
	        user.setGstNumber(userModel.getGstNumber());
	        user.setNumber(userModel.getNumber());

	        if (userModel.getRole() == null || userModel.getRole().isBlank()) {
	            user.setRole("ROLE_USER");
	        } else {
	            user.setRole(userModel.getRole());
	        }

	        userRepository.save(user);
	        return userModel;
	    }



	    public User findByUsername(String username) {
	        Optional<User> userOpt = userRepository.findByUsername(username);
	        return userOpt.orElse(null);
	    }


}
