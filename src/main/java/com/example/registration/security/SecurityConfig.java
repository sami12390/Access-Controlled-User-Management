// package com.example.registration.security;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.http.SessionCreationPolicy;
// import org.springframework.security.web.SecurityFilterChain;
// import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

// @Configuration
// public class SecurityConfig {

//     @Autowired
//     private JwtFilter jwtFilter;

//     @Bean
//     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

//         http
//             .csrf(csrf -> csrf.disable())
//             .authorizeHttpRequests(auth -> auth

//                 // Public API endpoints
//                 .requestMatchers("/api/users/login", "/api/users/register").permitAll()
//                 .requestMatchers("/api/zipcode/**").permitAll()

//                 // Public static frontend files
//                 .requestMatchers(
//                         "/", "/index.html", "/login.html", "/registeration.html", "/dashboard.html", "/admin.html", "/user-search.html", "/user.html", "/profile.html", "/edit.html",
//                         "/css/**", "/js/**", "/images/**"
//                 ).permitAll()

//                 // Role-based API access
//                 .requestMatchers("/api/admin/**").hasAuthority("ADMIN")
//                 .requestMatchers("/api/user/**").hasAuthority("USER")

//                 // Everything else must be authenticated
//                 .anyRequest().authenticated()
//             )
//             .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

//         // Add JWT filter before username/password filter
//         http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

//         return http.build();
//     }

//     @Bean
//     public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//         return config.getAuthenticationManager();
//     }
// }

package com.example.registration.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/login.html",
                                "/admin.html",
                                "/dashboard.html",
                                "/edit.html",
                                "/registration.html",
                                "/user.html",
                                "/user-search.html",
                                "/profile.html",
                                "/adduser.html",

                                // static files
                                "/images/**",
                                "/js/**",
                                "/css/**",

                                // backend endpoints
                                "/api/auth/login",
                                "/api/users/register",
                                "/api/users/all",
                                "/api/users/search",
                                "/api/users/**"
)
                        .permitAll()
                        .anyRequest().authenticated())

                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable());

        // JWT must come before UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
