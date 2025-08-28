package com.example.demo.utility;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtility {
    public final String SECRECT_KEY= "secret_key_example";

    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+ 1000*60*60*10)) // 10 hours
                .signWith(SignatureAlgorithm.HS256, SECRECT_KEY)
                .compact();
    }

    public String extractUsername(String Token){
        return Jwts.parser().setSigningKey(SECRECT_KEY)
                .parseClaimsJws(Token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails){
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername());
    }
}
