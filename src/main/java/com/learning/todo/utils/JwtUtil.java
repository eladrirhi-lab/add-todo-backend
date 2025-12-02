package com.learning.todo.utils;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final String secret = "MaCleSecreteTrèsLonguePourJWT1234567890";
	private final long expiration = 1000*60*60;
	
	public Key getSigingKey() {
		return Keys.hmacShaKeyFor(secret.getBytes()); 
	}
	
	public String generateToken(String username) {
	    
		return Jwts.builder()
					.setSubject(username)
					.setIssuedAt(new Date())
					.setExpiration(new Date( System.currentTimeMillis() + expiration) )
					.signWith(getSigingKey())
					.compact();
	}
	
	public String extractUsername(String token) {
		return Jwts.parserBuilder()
					.setSigningKey(getSigingKey())
					.build()
					.parseClaimsJws(token)
					.getBody()
					.getSubject();
	}
	
	public Boolean isValid(String token, String username) {
		return extractUsername(token).equals(username) && !isExpiredToken(token);
	}
	
	public Boolean isExpiredToken(String token) {
		return token != null && extractDate(token).before(new Date());
	}
	
	public Date extractDate(String token) {
			return Jwts.parserBuilder()
						.setSigningKey(getSigingKey())
						.build()
						.parseClaimsJws(token)
						.getBody()
						.getExpiration();
	}
	
}
