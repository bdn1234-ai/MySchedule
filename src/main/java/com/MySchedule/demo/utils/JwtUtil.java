package com.MySchedule.demo.utils;


import com.MySchedule.demo.entity.security.CustomUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class JwtUtil {

    private final SecretKey key;

    public JwtUtil(@Value("a4d04c13f3432d5669e9083d6d69f43eeb18f23ef9809535ce265f4a2326a6a1") String secret) {
        byte[] decodedKey = Base64.getDecoder().decode(secret);
        this.key = new SecretKeySpec(decodedKey, SignatureAlgorithm.HS512.getJcaName());
    }

    // Parse the token once and return the claims
    public Claims getClaims(String token) {
        //Todo: kiểm tra xem token có tương ứng với user bị khóa hay không/ hết hạn/ revoke check Redis
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String generateToken(CustomUserDetails userDetails) {

        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .claim("id", userDetails.getId())
                .claim("authorities", userDetails.getAuthorities())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key)
                .compact();
    }

    public String extractSub(String token) {
        return getClaims(token).getSubject();
    }

    public boolean validateToken(String token) {
        try {
            getClaims(token); // Just parse the token to validate it
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<String> extractRoles(String token) {
        List<?> rawAuthorities = getClaims(token).get("authorities", List.class);
        return rawAuthorities.stream()
                .map(authority -> authority instanceof LinkedHashMap ?
                        ((LinkedHashMap<?, ?>) authority).get("authority").toString() :
                        authority.toString())
                .collect(Collectors.toList());
    }
}

