package com.mdaamish.springSecLearn;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
@Component
public class JwtService {
	@Autowired
	UserRepo repo;
     private final String SECRET_KEY="mysupersecretkeywhichisatleast32charsandthenameisaamish";
     public String generateToken(String username) {
    	return Jwts.builder()
    			.setSubject(username)
    			.setIssuedAt(new Date(System.currentTimeMillis()))
    			.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
    			.signWith(getKey(),SignatureAlgorithm.HS256)
    			.compact();	
     }
     public String extractUserName(String token) {
    	 return extractAllClaims(token).getSubject();
     }
     private Claims extractAllClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
	public boolean isTokenValid(String token,UserDetails userDetails) {
    	 return extractUserName(token).equals(userDetails.getUsername())&&!isTokenExpired(token);
     }
     public boolean isTokenExpired(String token) {
    	 return extractAllClaims(token).getExpiration().before(new Date());
     }
	private Key getKey() {
	    byte[]bytes=Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(bytes);
	}
}
