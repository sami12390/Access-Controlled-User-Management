// package com.example.registration.util;

// import io.jsonwebtoken.*;
// import io.jsonwebtoken.security.Keys;
// import org.springframework.stereotype.Component;

// import java.util.Date;
// import java.util.HashMap;
// import java.util.Map;
// import javax.crypto.SecretKey;

// @Component
// public class JwtUtil {

//     // 256-bit key
//     private final SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

//     // Token valid for 24 hours
//     private final long EXPIRATION = 24 * 60 * 60 * 1000;

//     // ✔️ SIMPLE generateToken(username)
//     public String generateToken(String username) {
//         Map<String, Object> claims = new HashMap<>();
//         return createToken(claims, username);
//     }

//     // Internal token builder
//     private String createToken(Map<String, Object> claims, String subject) {
//         return Jwts.builder()
//                 .setClaims(claims)
//                 .setSubject(subject)
//                 .setIssuedAt(new Date())
//                 .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
//                 .signWith(key)
//                 .compact();
//     }

//     // ✔️ VALIDATE TOKEN (token + username)
//     public boolean validateToken(String token, String username) {
//         try {
//             String extractedUsername = extractUsername(token);
//             return extractedUsername.equals(username) && !isTokenExpired(token);
//         } catch (Exception e) {
//             return false;
//         }
//     }

//     public String extractUsername(String token) {
//         return extractAllClaims(token).getSubject();
//     }

//     private boolean isTokenExpired(String token) {
//         return extractAllClaims(token).getExpiration().before(new Date());
//     }

//     private Claims extractAllClaims(String token) {
//         return Jwts.parserBuilder()
//                 .setSigningKey(key)
//                 .build()
//                 .parseClaimsJws(token)
//                 .getBody();
//     }
// }
