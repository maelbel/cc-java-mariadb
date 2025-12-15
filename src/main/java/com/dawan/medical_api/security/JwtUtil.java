package com.dawan.medical_api.security;

import java.time.Instant;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

/**
 * Simple JWT utility for creating and validating tokens.
 * This is a minimal implementation intended for demo/development.
 */
@Component
public class JwtUtil {

    @Value("${jwt.secret:changeit}")
    private String jwtSecret;

    @Value("${jwt.expiration-time:3600000}")
    private long expirationMilliseconds;

    public String generateToken(String username) {
        Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
        Instant now = Instant.now();
        return JWT.create()
                .withSubject(username)
                .withIssuedAt(Date.from(now))
                .withExpiresAt(Date.from(now.plusMillis(expirationMilliseconds)))
                .sign(algorithm);
    }

    public java.util.Optional<String> validateTokenAndGetSubject(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);
            return java.util.Optional.ofNullable(jwt.getSubject());
        } catch (JWTVerificationException ex) {
            return java.util.Optional.empty();
        }
    }
}
