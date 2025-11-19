package com.event.SpringEventWithJwt.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.event.SpringEventWithJwt.Entity.User;
import com.event.SpringEventWithJwt.Request.UserRequest;
import com.event.SpringEventWithJwt.ResponseHandler.ResponseHandler;
import com.event.SpringEventWithJwt.Security.JwtUtil;
import com.event.SpringEventWithJwt.Service.UserService;

import java.io.Serializable;
import java.util.Map;
import java.util.HashMap;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/UserRegisteration")
public class UserController {
    
    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;
    
    @PostMapping("/Register")
    public ResponseEntity<?> register(@RequestBody UserRequest userModel){
        try {
            UserRequest saved = userService.register(userModel);
            return ResponseHandler.generate(saved,"User registered Successfully",HttpStatus.OK);
        } catch (RuntimeException e) {
            return ResponseHandler.generate(null, e.getMessage(), HttpStatus.CONFLICT);
        }
    }
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Serializable>> login(@RequestBody User user) {
        try {
            Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
            );
            
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtil.generateToken(userDetails); // this line generate the token with username
            User dbuser = userService.findByUsername(user.getUsername());
            
            Map<String, Serializable> response = new HashMap<>();
            response.put("token", token);
            response.put("username", dbuser.getUsername());
            response.put("company", dbuser.getCompany() == null ? "" : dbuser.getCompany());
            response.put("id", dbuser.getId());
            response.put("email", dbuser.getEmail());
            response.put("address", dbuser.getAddress());
            response.put("role", dbuser.getRole());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Serializable> errorResponse = new HashMap<>();
            errorResponse.put("error", "Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user")
     public  String  UserPage() {
    	
		return " User Page";
		
    }
    
}