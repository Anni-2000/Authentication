package com.event.SpringEventWithJwt.Security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.event.SpringEventWithJwt.Service.CustomUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component//OncePerRequestFilter is a Spring Framework filter that guarantees the filter is executed only once per HTTP request, even if the request passes through multiple filter chains.
public class JwtFilter extends OncePerRequestFilter {
	
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    
   


@Override
protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
		throws ServletException, IOException {
	// TODO Auto-generated method stub
	String authHeader = request.getHeader("Authorization");
    if (authHeader == null || !authHeader.startsWith("Bearer ")){
        filterChain.doFilter(request,response);
        return;
    }
    String token = authHeader.substring(7);  // Remove "Bearer " prefix


try {
    String username = jwtUtil.extractUsername(token);  // extract username from token
  if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
  UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);
   if(jwtUtil.validateToken(token, userDetails)) {
	   
	// Create authentication object
       UsernamePasswordAuthenticationToken authenticationToken =
           new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
	   
       //Add request Details
     
	authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	
	// Set authentication in security context
    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
}
}
}
catch (Exception e) {
response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);  // 401 Unauthorized
return;
}
filterChain.doFilter(request,response);
   }
}

