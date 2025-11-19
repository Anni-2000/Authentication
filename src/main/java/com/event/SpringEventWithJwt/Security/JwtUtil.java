package com.event.SpringEventWithJwt.Security;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {	
	 private static  final String  SECRET_KEY_STRING="IJIAF5SEsiklJF3mLiPG9nVb5vRkw37B"; //Uses a hardcoded 32-character secret key for HMAC-SHA256 signing
	 //Converts the string to a proper cryptographic key using JJWT's utility
    private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());
    //Token Generation  Code
    public String generateToken(UserDetails userDetails){
        Map<String, Object>claims =new HashMap<>();
        claims.put("authorities",userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList());
        return Jwts.builder()
                .setClaims(claims)
                .setSubject( userDetails             // Add user authorities
                .getUsername())                     // Set username as subject
                .setIssuedAt(new Date())            // Current timestamp
                .setExpiration(new Date(System.currentTimeMillis()+1000 * 60 * 60))         //1 hour expiry
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)                               // Sign with HMAC-SHA256
                .compact();                                                                  // Build the token string
    }
	//Token Validation (validateToken)
    public boolean validateToken(String token,UserDetails userDetails) {
		return extractUsername(token).equals(userDetails.getUsername());}
	


public String extractUsername(String token) {
	// TODO Auto-generated method stub
	return Jwts.parserBuilder()
			.setSigningKey(SECRET_KEY)
			.build()
			.parseClaimsJws(token)    // Validates signature and expiration automatical
			.getBody()
			.getSubject();           // Extracts the username
}

}