package com.edutech.progressive.jwt;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.repository.CustomerRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    private final CustomerRepository customerRepository;

    private final String secret =
            "secretKey0000000000000000000000000000";

    private final int expiration = 86400;

    public JwtUtil(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    private Key getSigningKey() {

        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String username) {

        Customers customer =
                customerRepository.findByUsername(username);

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer not found");
        }

        Map<String, Object> claims = new HashMap<>();

        claims.put("role", customer.getRole());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis()
                                + expiration * 1000L))
                .signWith(
                        getSigningKey(),
                        SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims extractAllClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token) {

        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenExpired(String token) {

        try {
            return extractAllClaims(token)
                    .getExpiration()
                    .before(new Date());

        } catch (ExpiredJwtException e) {
            return true;
        }
    }

    public boolean validateToken(
            String token,
            UserDetails userDetails) {

        try {
            String username = extractUsername(token);

            return username.equals(userDetails.getUsername())
                    && !isTokenExpired(token);

        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}