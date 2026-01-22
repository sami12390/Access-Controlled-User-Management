// package com.example.registration.controller;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;
// import com.example.registration.util.JwtUtil;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.Map;

// @RestController
// @RequestMapping("/api/auth")
// @CrossOrigin(origins = "*")
// public class AuthController {

//     @Autowired
//     private UserRepository repo;

//     @Autowired
//     private JwtUtil jwtUtil;

//     // LOGIN
//     @PostMapping("/login")
//     public ResponseEntity<?> login(@RequestBody Map<String, String> req) {

//         String username = req.get("username");
//         String password = req.get("password");

//         User user = repo.findByUsername(username).orElse(null);

//         if (user == null || !user.getPassword().equals(password)) {
//             return ResponseEntity.status(401).body(Map.of("error", "Invalid username or password"));
//         }

//         String token = jwtUtil.generateToken(username);

//         return ResponseEntity.ok(Map.of(
//                 "token", token,
//                 "id", user.getId(),
//                 "role", user.getRole(),
//                 "username", user.getUsername()
//         ));
//     }

//     // REGISTER
//     @PostMapping("/register")
//     public ResponseEntity<?> register(@RequestBody User user) {

//         if (repo.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
//         }

//         if (repo.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
//         }

//         if (user.getRole() == null || user.getRole().isBlank()) {
//             user.setRole("USER");
//         }

//         repo.save(user);

//         return ResponseEntity.ok(Map.of("message", "Registration successful"));
//     }
// }


package com.example.registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.registration.repository.UserRepository;
import com.example.registration.security.JwtUtil;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {

        String username = loginData.get("username");
        String password = loginData.get("password");

        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> {
                    String role = (user.getRole() != null) ? user.getRole() : "USER";

                    String token = jwtUtil.generateToken(
                            user.getUsername(),
                            role,
                            user.getId());

                    return ResponseEntity.ok(Map.of(
                            "message", "Login successful",
                            "token", token,
                            "role", role,
                            "id", user.getId()
                    ));
                })
                .orElse(ResponseEntity.status(401)
                        .body(Map.of("error", "Invalid username or password")));
    }
}
