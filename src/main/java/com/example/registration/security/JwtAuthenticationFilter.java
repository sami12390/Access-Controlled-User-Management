// package com.example.registration.security;

// import jakarta.servlet.FilterChain;
// import jakarta.servlet.ServletException;
// import jakarta.servlet.http.*;
// import org.springframework.security.core.context.SecurityContextHolder;
// import
// org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.util.StringUtils;
// import org.springframework.web.filter.OncePerRequestFilter;

// import java.io.IOException;

// public class JwtAuthenticationFilter extends OncePerRequestFilter {

// private final JwtUtil jwtUtil;
// private final CustomUserDetailsService userDetailsService;

// public JwtAuthenticationFilter(JwtUtil jwtUtil, CustomUserDetailsService uds)
// {
// this.jwtUtil = jwtUtil;
// this.userDetailsService = uds;
// }

// @Override
// protected void doFilterInternal(HttpServletRequest req, HttpServletResponse
// res, FilterChain chain)
// throws ServletException, IOException {

// String header = req.getHeader("Authorization");
// String token = null;
// if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
// token = header.substring(7);
// }

// if (token != null && jwtUtil.validateToken(token)) {
// String username = jwtUtil.getUsername(token);
// UserDetails userDetails = userDetailsService.loadUserByUsername(username);
// UsernamePasswordAuthenticationToken auth =
// new UsernamePasswordAuthenticationToken(userDetails, null,
// userDetails.getAuthorities());
// SecurityContextHolder.getContext().setAuthentication(auth);
// }
// chain.doFilter(req, res);
// }
// }
