// package com.example.registration.security;

// import com.example.registration.util.JwtUtil;
// import jakarta.servlet.FilterChain;
// import jakarta.servlet.ServletException;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
// import org.springframework.stereotype.Component;
// import org.springframework.web.filter.OncePerRequestFilter;

// import java.io.IOException;

// @Component
// public class JwtFilter extends OncePerRequestFilter {

//     @Autowired
//     private JwtUtil jwtUtil;

//     @Autowired
//     private CustomUserDetailsService userDetailsService;

//     @Override
//     protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
//             throws IOException, ServletException {

//         String path = request.getServletPath();

//         // Skip public endpoints
//         if (path.equals("/api/users/login") ||
//             path.equals("/api/users/register") ||
//             path.endsWith(".html") ||
//             path.startsWith("/css/") ||
//             path.startsWith("/js/") ||
//             path.startsWith("/images/")) {

//             chain.doFilter(request, response);
//             return;
//         }

//         String authHeader = request.getHeader("Authorization");

//         if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//             response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//             response.getWriter().write("Missing token");
//             return;
//         }

//         String token = authHeader.substring(7);
//         String username;

//         try {
//             username = jwtUtil.extractUsername(token);
//         } catch (Exception e) {
//             response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//             response.getWriter().write("Invalid or expired token");
//             return;
//         }

//         if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

//             UserDetails userDetails = userDetailsService.loadUserByUsername(username);

//             if (jwtUtil.validateToken(token, username)) {

//                 UsernamePasswordAuthenticationToken authToken =
//                         new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

//                 authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

//                 SecurityContextHolder.getContext().setAuthentication(authToken);
//             }
//         }

//         chain.doFilter(request, response);
//     }
// }

// package com.example.registration.security;

// import io.jsonwebtoken.Claims;
// import jakarta.servlet.FilterChain;
// import jakarta.servlet.ServletException;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;
// import org.springframework.stereotype.Component;
// import org.springframework.web.filter.OncePerRequestFilter;

// import java.io.IOException;

// @Component
// public class JwtFilter extends OncePerRequestFilter {

//     private final JwtUtil jwtUtil;

//     public JwtFilter(JwtUtil jwtUtil) {
//         this.jwtUtil = jwtUtil;
//     }

    // @Override
    // protected void doFilterInternal(HttpServletRequest req, HttpServletResponse
    // res, FilterChain chain)
    // throws ServletException, IOException {

    // String uri = req.getRequestURI();

    // // Allow login and register without token
    // if (uri.contains("/api/auth/login") || uri.contains("/api/users/register")) {
    // chain.doFilter(req, res);
    // return;
    // }

    // String authHeader = req.getHeader("Authorization");

    // if (authHeader == null || !authHeader.startsWith("Bearer ")) {
    // res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    // return;
    // }

    // String token = authHeader.substring(7);

    // try {
    // Claims claims = jwtUtil.extractClaims(token);
    // req.setAttribute("claims", claims);
    // chain.doFilter(req, res);

    // } catch (Exception e) {
    // res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    // }
    // }

    // @Override
    // protected void doFilterInternal(HttpServletRequest req, HttpServletResponse
    // res, FilterChain chain)
    // throws ServletException, IOException {

    // String uri = req.getRequestURI();

    // // Allow HTML, CSS, JS, images, login, register
    // if (uri.endsWith(".html") ||
    // uri.endsWith(".js") ||
    // uri.endsWith(".css") ||
    // uri.startsWith("/images/") ||
    // uri.contains("/api/auth/login") ||
    // uri.contains("/api/users/register")) {
    // chain.doFilter(req, res);
    // return;
    // }

    // String authHeader = req.getHeader("Authorization");

    // if (authHeader == null || !authHeader.startsWith("Bearer ")) {
    // res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    // return;
    // }

    // String token = authHeader.substring(7);

    // try {
    // Claims claims = jwtUtil.extractClaims(token);
    // req.setAttribute("claims", claims);
    // chain.doFilter(req, res);

    // } catch (Exception e) {
    // res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    // }
    // }

    // niche vala tha 

//     @Override
//     protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
//             throws ServletException, IOException {

//         String uri = req.getRequestURI();

//         // Allow static files & public endpoints
//         if (uri.endsWith(".html") ||
//                 uri.endsWith(".js") ||
//                 uri.endsWith(".css") ||
//                 uri.endsWith(".png") ||
//                 uri.endsWith(".jpg") ||
//                 uri.endsWith(".jpeg") ||
//                 uri.endsWith(".ico") || // ⬅ important: fixes favicon 401
//                 uri.equals("/") ||
//                 uri.contains("/api/auth/login") ||
//                 uri.contains("/api/users/register")) {
//             chain.doFilter(req, res);
//             return;
//         }

//         // Allow OPTIONS preflight requests
//         if (req.getMethod().equalsIgnoreCase("OPTIONS")) {
//             chain.doFilter(req, res);
//             return;
//         }

//         String authHeader = req.getHeader("Authorization");

//         if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//             res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//             return;
//         }

//         String token = authHeader.substring(7);

//         try {
//             Claims claims = jwtUtil.extractClaims(token);
//             req.setAttribute("claims", claims);
//             chain.doFilter(req, res);

//         } catch (Exception e) {
//             res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//         }
//     }

// }
package com.example.registration.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        String uri = req.getRequestURI();

        // Allow public resources
        if (uri.endsWith(".html") ||
                uri.endsWith(".js") ||
                uri.endsWith(".css") ||
                uri.endsWith(".png") ||
                uri.endsWith(".jpg") ||
                uri.endsWith(".jpeg") ||
                uri.endsWith(".ico") ||
                uri.equals("/") ||
                uri.contains("/api/auth/login") ||
                uri.contains("/api/users/register")) {
            chain.doFilter(req, res);
            return;
        }

        // Allow OPTIONS
        if (req.getMethod().equalsIgnoreCase("OPTIONS")) {
            chain.doFilter(req, res);
            return;
        }

        String authHeader = req.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String token = authHeader.substring(7);

        try {
            Claims claims = jwtUtil.extractClaims(token);
            String username = claims.getSubject();
            String role = claims.get("role", String.class);

            // ROLE MUST START WITH "ROLE_"
            List<GrantedAuthority> authorities =
                    List.of(new SimpleGrantedAuthority("ROLE_" + role));

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(username, null, authorities);

            SecurityContextHolder.getContext().setAuthentication(authentication);

            chain.doFilter(req, res);

        } catch (Exception e) {
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
    }
}
