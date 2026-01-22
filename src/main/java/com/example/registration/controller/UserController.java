// package com.example.registration.controller;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;
// import com.example.registration.security.JwtUtil;
// import jakarta.validation.Valid;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.util.Map;

// @RestController
// @RequestMapping("/api/users")
// @CrossOrigin(origins = "*")
// public class UserController {

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private JwtUtil jwtUtil; // helper for token generation

//     // ✅ REGISTER
//     @PostMapping("/register")
//     public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
//         if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(
//                     Map.of("error", "Username already exists", "loginLink", "/login.html"));
//         }
//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(
//                     Map.of("error", "Email already exists", "loginLink", "/login.html"));
//         }

//         if (user.getRole() == null || user.getRole().isBlank()) {
//             user.setRole("USER");
//         }

//         userRepository.save(user);
//         return ResponseEntity.ok(Map.of(
//                 "message", "Registration successful! You can now login.",
//                 "loginLink", "/login.html"));
//     }

//     // ✅ LOGIN (returns JWT)
// @PostMapping("/login")
// public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {
//     String username = loginData.get("username");
//     String password = loginData.get("password");

//     return userRepository.findByUsername(username)
//             .filter(user -> user.getPassword().equals(password)) // NOTE: plain-text for demo
//             .map(user -> {
//                 String role = (user.getRole() != null) ? user.getRole() : "USER";

//                 // ✅ Wrap role into a Map for JWT claims
//                 Map<String, Object> claims = Map.of("role", role);

//                 // ✅ Generate JWT token properly
//                 String token = jwtUtil.generateToken(user.getUsername(), claims);

//                 return ResponseEntity.ok(Map.of(
//                         "message", "Login successful",
//                         "token", token,
//                         "role", role,
//                         "id", user.getId()
//                 ));
//             })
//             .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or password")));
// }

//     // ✅ GET ALL USERS
//     @GetMapping("/all")
//     public ResponseEntity<?> getAllUsers() {
//         return ResponseEntity.ok(userRepository.findAll());
//     }

//     // ✅ GET USER BY ID
//     @GetMapping("/{id}")
//     public ResponseEntity<?> getUserById(@PathVariable Long id) {
//         return userRepository.findById(id)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ UPDATE USER DETAILS
//     @PutMapping("/{id}")
//     public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody Map<String, String> updates) {
//         return userRepository.findById(id).map(user -> {
//             if (updates.containsKey("firstName"))
//                 user.setFirstName(updates.get("firstName"));
//             if (updates.containsKey("lastName"))
//                 user.setLastName(updates.get("lastName"));
//             if (updates.containsKey("email"))
//                 user.setEmail(updates.get("email"));
//             if (updates.containsKey("phone"))
//                 user.setPhone(updates.get("phone"));
//             if (updates.containsKey("address"))
//                 user.setAddress(updates.get("address"));
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "User updated successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ RESET PASSWORD
//     @PutMapping("/{id}/reset-password")
//     public ResponseEntity<?> resetPassword(@PathVariable Long id, @RequestBody Map<String, String> body) {
//         String newPassword = body.get("password");
//         return userRepository.findById(id).map(user -> {
//             user.setPassword(newPassword);
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "Password reset successful"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ DELETE USER
//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//         return userRepository.findById(id).map(user -> {
//             userRepository.delete(user);
//             return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ UPLOAD IMAGE
//     @PostMapping("/{id}/upload")
//     public ResponseEntity<?> uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
//         return userRepository.findById(id).map(user -> {
//             if (!file.getContentType().startsWith("image/")) {
//                 return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
//             }
//             user.setUploadedImage(true);
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "File uploaded successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }
// }

// package com.example.registration.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;

// import jakarta.validation.Valid;
// import java.util.Map;

// @RestController
// @RequestMapping("/api/users")
// @CrossOrigin(origins = "*") // Allow frontend requests
// public class UserController {

//     @Autowired
//     private UserRepository userRepository;

//     // REGISTER
//     // @PostMapping("/register")
//     // public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
//     // if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//     // return ResponseEntity.badRequest().body(
//     // Map.of("error", "Username already exists", "loginLink", "/login.html"));
//     // }
//     // if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//     // return ResponseEntity.badRequest().body(
//     // Map.of("error", "Email already exists", "loginLink", "/login.html"));
//     // }

//     // userRepository.save(user);
//     // return ResponseEntity.ok(
//     // Map.of("message", "Registration successful! You can now login.", "loginLink",
//     // "/login.html"));
//     // }

//     @PostMapping("/register")
//     public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
//         if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(
//                     Map.of("error", "Username already exists", "loginLink", "/login.html"));
//         }
//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(
//                     Map.of("error", "Email already exists", "loginLink", "/login.html"));
//         }

//         // Set default role if not provided
//         if (user.getRole() == null || user.getRole().isBlank()) {
//             user.setRole("USER");
//         }

//         userRepository.save(user);
//         return ResponseEntity.ok(
//                 Map.of("message", "Registration successful! You can now login.", "loginLink", "/login.html"));
//     }

//     // LOGIN
//     // @PostMapping("/login")
//     // public ResponseEntity<?> loginUser(@RequestBody Map<String, String>
//     // loginData) {
//     // String username = loginData.get("username");
//     // String password = loginData.get("password");

//     // return userRepository.findByUsername(username)
//     // .filter(user -> user.getPassword().equals(password)) // ⚠ plain text check
//     // .map(user -> ResponseEntity.ok(Map.of("message", "Login successful")))
//     // .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or
//     // password")));
//     // }

//     @PostMapping("/login")
//     public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {
//         String username = loginData.get("username");
//         String password = loginData.get("password");

//         return userRepository.findByUsername(username)
//                 .filter(user -> user.getPassword().equals(password))
//                 .map(user -> {
//                     // Ensure role is never null
//                     String role = (user.getRole() != null) ? user.getRole() : "USER";

//                     return ResponseEntity.ok(Map.of(
//                             "message", "Login successful",
//                             "role", role,
//                             "id", user.getId()));
//                 })
//                 .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or password")));
//     }

//     // Get all users
//     @GetMapping("/all")
//     public ResponseEntity<?> getAllUsers() {
//         return ResponseEntity.ok(userRepository.findAll());
//     }

//     // Get user by ID
//     @GetMapping("/{id}")
//     public ResponseEntity<?> getUserById(@PathVariable Long id) {
//         return userRepository.findById(id)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.notFound().build());
//     }

//     // Update user details (firstName, lastName, email, phone, address)
//     @PutMapping("/{id}")
//     public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody Map<String, String> updates) {
//         return userRepository.findById(id).map(user -> {
//             if (updates.containsKey("firstName"))
//                 user.setFirstName(updates.get("firstName"));
//             if (updates.containsKey("lastName"))
//                 user.setLastName(updates.get("lastName"));
//             if (updates.containsKey("email"))
//                 user.setEmail(updates.get("email"));
//             if (updates.containsKey("phone"))
//                 user.setPhone(updates.get("phone"));
//             if (updates.containsKey("address"))
//                 user.setAddress(updates.get("address"));
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "User updated successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // Reset user password
//     @PutMapping("/{id}/reset-password")
//     public ResponseEntity<?> resetPassword(@PathVariable Long id, @RequestBody Map<String, String> body) {
//         String newPassword = body.get("password");
//         return userRepository.findById(id).map(user -> {
//             user.setPassword(newPassword);
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "Password reset successful"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // Delete user
//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//         return userRepository.findById(id).map(user -> {
//             userRepository.delete(user);
//             return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     @PostMapping("/{id}/upload")
//     public ResponseEntity<?> uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
//         return userRepository.findById(id).map(user -> {
//             if (!file.getContentType().startsWith("image/")) {
//                 return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
//             }
//             // Save file to folder or database (implement as needed)
//             user.setUploadedImage(true); // add this field in User entity
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "File uploaded"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     @PostMapping("/add")
// public ResponseEntity<?> addUser(@Valid @RequestBody User user) {
//     // Check if username already exists
//     if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//         return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
//     }

//     // Check if email already exists
//     if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//         return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
//     }

//     // Default role if not provided
//     if (user.getRole() == null || user.getRole().isBlank()) {
//         user.setRole("USER");
//     }

//     // Default status if not provided
//     if (user.getStatus() == null || user.getStatus().isBlank()) {
//         user.setStatus("Active");
//     }

//     userRepository.save(user);
//     return ResponseEntity.ok(Map.of("message", "User added successfully"));
// }

// }

//  **************************************************************
// package com.example.registration.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;
// // import com.example.registration.util;
// import com.example.registration.util.JwtUtil;

// import jakarta.validation.Valid;
// import java.util.*;

// @RestController
// @RequestMapping("/api/users")
// @CrossOrigin(origins = "*") // Allow frontend requests
// public class UserController {

//     @Autowired
//     private UserRepository userRepository;

//     // ✅ REGISTER
//     @PostMapping("/register")
//     public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
//         if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Username already exists", "loginLink", "/login.html"));
//         }
//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Email already exists", "loginLink", "/login.html"));
//         }

//         if (user.getRole() == null || user.getRole().isBlank()) {
//             user.setRole("USER");
//         }

//         if (user.getStatus() == null || user.getStatus().isBlank()) {
//             user.setStatus("Active");
//         }

//         userRepository.save(user);
//         return ResponseEntity.ok(Map.of("message", "Registration successful! You can now login.", "loginLink", "/login.html"));
//     }

//     // ✅ LOGIN
//     @Autowired
// private JwtUtil jwtUtil;
//     @PostMapping("/login")
// public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {

//     String username = loginData.get("username");
//     String password = loginData.get("password");

//     return userRepository.findByUsername(username)
//             .filter(user -> user.getPassword().equals(password))
//             .map(user -> {

//                 String token = jwtUtil.generateToken(username);

//                 return ResponseEntity.ok(Map.of(
//                         "message", "Login successful",
//                         "token", token,
//                         "role", user.getRole(),
//                         "id", user.getId()
//                 ));
//             })
//             .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or password")));
// }

// //     @Autowired
// // private JwtUtil jwtUtil;

// // @PostMapping("/login")
// // public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {

// //     String username = loginData.get("username");
// //     String password = loginData.get("password");

// //     return userRepository.findByUsername(username)
// //             .filter(user -> user.getPassword().equals(password))
// //             .map(user -> {

// //                 String role = (user.getRole() != null) ? user.getRole() : "USER";

// //                 Map<String, Object> claims = Map.of("role", role, "userId", user.getId());

// //                 String token = jwtUtil.generateToken(username, claims);

// //                 return ResponseEntity.ok(Map.of(
// //                         "message", "Login successful",
// //                         "token", token,
// //                         "role", role,
// //                         "id", user.getId()
// //                 ));
// //             })
// //             .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or password")));
// // }

//     // ✅ Get all users
//     @GetMapping("/all")
//     public ResponseEntity<?> getAllUsers() {
//         return ResponseEntity.ok(userRepository.findAll());
//     }

//     // ✅ Get user by ID
//     @GetMapping("/{id}")
//     public ResponseEntity<?> getUserById(@PathVariable Long id) {
//         return userRepository.findById(id)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Update user details
//     @PutMapping("/{id}")
//     public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody Map<String, String> updates) {
//         return userRepository.findById(id).map(user -> {
//             if (updates.containsKey("firstName")) user.setFirstName(updates.get("firstName"));
//             if (updates.containsKey("lastName")) user.setLastName(updates.get("lastName"));
//             if (updates.containsKey("email")) user.setEmail(updates.get("email"));
//             if (updates.containsKey("phone")) user.setPhone(updates.get("phone"));
//             if (updates.containsKey("address")) user.setAddress(updates.get("address"));
//             if (updates.containsKey("status")) user.setStatus(updates.get("status"));
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "User updated successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Reset user password
//     @PutMapping("/{id}/reset-password")
//     public ResponseEntity<?> resetPassword(@PathVariable Long id, @RequestBody Map<String, String> body) {
//         String newPassword = body.get("password");
//         return userRepository.findById(id).map(user -> {
//             user.setPassword(newPassword);
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "Password reset successful"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Delete user
//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//         return userRepository.findById(id).map(user -> {
//             userRepository.delete(user);
//             return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Upload ID or image
//     @PostMapping("/{id}/upload")
//     public ResponseEntity<?> uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
//         return userRepository.findById(id).map(user -> {
//             if (!file.getContentType().startsWith("image/")) {
//                 return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
//             }
//             user.setUploadedImage(true);
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "File uploaded successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Add new user (by Admin)
//     @PostMapping("/add")
//     public ResponseEntity<?> addUser(@Valid @RequestBody User user) {
//         if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
//         }

//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
//         }

//         if (user.getRole() == null || user.getRole().isBlank()) {
//             user.setRole("USER");
//         }

//         if (user.getStatus() == null || user.getStatus().isBlank()) {
//             user.setStatus("Active");
//         }

//         userRepository.save(user);
//         return ResponseEntity.ok(Map.of("message", "User added successfully"));
//     }

//     // ✅ Search users by username and/or status
//     @GetMapping("/search")
//     public ResponseEntity<?> searchUsers(
//             @RequestParam(required = false) String username,
//             @RequestParam(required = false) String status) {

//         List<User> users;

//         boolean hasUsername = (username != null && !username.trim().isEmpty());
//         boolean hasStatus = (status != null && !status.trim().isEmpty());

//         if (hasUsername && hasStatus) {
//             users = userRepository.findByUsernameStartingWithIgnoreCaseAndStatusIgnoreCase(username.trim(), status.trim());
//         } else if (hasUsername) {
//             users = userRepository.findByUsernameStartingWithIgnoreCase(username.trim());
//         } else if (hasStatus) {
//             users = userRepository.findByStatusIgnoreCase(status.trim());
//         } else {
//             users = userRepository.findAll();
//         }

//         return ResponseEntity.ok(users);
//     }
// }

// ************************************************

// package com.example.registration.controller;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;
// import com.example.registration.util.JwtUtil;
// import jakarta.validation.Valid;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import java.util.*;

// @RestController
// @RequestMapping("/api/users")
// @CrossOrigin(origins = "*")
// public class UserController {

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private JwtUtil jwtUtil;

//     // ---------------------------------------------------------
//     // REGISTER
//     // ---------------------------------------------------------
//     @PostMapping("/register")
//     public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
//         if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
//         }
//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
//         }

//         if (user.getRole() == null || user.getRole().isBlank())
//             user.setRole("USER");
//         if (user.getStatus() == null || user.getStatus().isBlank())
//             user.setStatus("Active");

//         userRepository.save(user);
//         return ResponseEntity.ok(Map.of("message", "Registration successful"));
//     }

//     // ---------------------------------------------------------
//     // LOGIN  (THIS WAS MISSING!)
//     // ---------------------------------------------------------
//     @PostMapping("/login")
//     public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {

//         String username = loginData.get("username");
//         String password = loginData.get("password");

//         return userRepository.findByUsername(username)
//                 .filter(user -> user.getPassword().equals(password))
//                 .map(user -> {

//                     // generate JWT token
//                     String token = jwtUtil.generateToken(username);

//                     return ResponseEntity.ok(Map.of(
//                             "message", "Login successful",
//                             "token", token,
//                             "role", user.getRole(),
//                             "id", user.getId()
//                     ));
//                 })
//                 .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid username or password")));
//     }

//     // ---------------------------------------------------------
//     // GET ALL USERS
//     // ---------------------------------------------------------
//     @GetMapping("/all")
//     public ResponseEntity<?> getAllUsers() {
//         return ResponseEntity.ok(userRepository.findAll());
//     }

//     // ---------------------------------------------------------
//     // GET USER BY ID
//     // ---------------------------------------------------------
//     @GetMapping("/{id}")
//     public ResponseEntity<?> getUserById(@PathVariable Long id) {
//         return userRepository.findById(id)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.notFound().build());
//     }

//     // ---------------------------------------------------------
//     // UPDATE USER (Admin)
//     // ---------------------------------------------------------
//     @PutMapping("/{id}")
//     public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody Map<String, String> updates) {
//         return userRepository.findById(id).map(user -> {
//             if (updates.containsKey("firstName")) user.setFirstName(updates.get("firstName"));
//             if (updates.containsKey("lastName")) user.setLastName(updates.get("lastName"));
//             if (updates.containsKey("email")) user.setEmail(updates.get("email"));
//             if (updates.containsKey("phone")) user.setPhone(updates.get("phone"));
//             if (updates.containsKey("address")) user.setAddress(updates.get("address"));
//             if (updates.containsKey("status")) user.setStatus(updates.get("status"));
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "User updated successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ---------------------------------------------------------
//     // RESET PASSWORD
//     // ---------------------------------------------------------
//     @PutMapping("/{id}/reset-password")
//     public ResponseEntity<?> resetPassword(@PathVariable Long id, @RequestBody Map<String, String> body) {
//         return userRepository.findById(id).map(user -> {
//             user.setPassword(body.get("password"));
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "Password reset successful"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ---------------------------------------------------------
//     // DELETE USER
//     // ---------------------------------------------------------
//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//         return userRepository.findById(id).map(user -> {
//             userRepository.delete(user);
//             return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ---------------------------------------------------------
//     // UPLOAD IMAGE
//     // ---------------------------------------------------------
//     @PostMapping("/{id}/upload")
//     public ResponseEntity<?> uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
//         return userRepository.findById(id).map(user -> {
//             if (!file.getContentType().startsWith("image/")) {
//                 return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
//             }
//             user.setUploadedImage(true);
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "File uploaded successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ---------------------------------------------------------
//     // ADMIN ADD USER
//     // ---------------------------------------------------------
//     @PostMapping("/add")
//     public ResponseEntity<?> addUser(@Valid @RequestBody User user) {

//         if (userRepository.findByUsername(user.getUsername()).isPresent())
//             return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));

//         if (userRepository.findByEmail(user.getEmail()).isPresent())
//             return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));

//         if (user.getRole() == null || user.getRole().isBlank())
//             user.setRole("USER");

//         if (user.getStatus() == null || user.getStatus().isBlank())
//             user.setStatus("Active");

//         userRepository.save(user);
//         return ResponseEntity.ok(Map.of("message", "User added successfully"));
//     }

// }

// ################################################

// package com.example.registration.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;
// import com.example.registration.security.JwtUtil;

// import jakarta.validation.Valid;
// import java.util.*;

// @RestController
// @RequestMapping("/api/users")
// @CrossOrigin(origins = "*")
// public class UserController {

//     @Autowired
//     private UserRepository userRepository;

//     // ✅ REGISTER
//     @PostMapping("/register")
//     public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {

//         if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(
//                     Map.of("error", "Username already exists", "loginLink", "/login.html"));
//         }

//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(
//                     Map.of("error", "Email already exists", "loginLink", "/login.html"));
//         }

//         if (user.getRole() == null || user.getRole().isBlank()) {
//             user.setRole("USER");
//         }

//         if (user.getStatus() == null || user.getStatus().isBlank()) {
//             user.setStatus("Active");
//         }

//         userRepository.save(user);

//         return ResponseEntity.ok(
//                 Map.of("message", "Registration successful! You can now login.", "loginLink", "/login.html"));
//     }

//     // ✅ LOGIN
//     // @PostMapping("/login")

//     // public ResponseEntity<?> loginUser(@RequestBody Map<String, String>
//     // loginData) {

//     // String username = loginData.get("username");
//     // String password = loginData.get("password");

//     // return userRepository.findByUsername(username)
//     // .filter(user -> user.getPassword().equals(password))
//     // .map(user -> {

//     // String role = (user.getRole() != null) ? user.getRole() : "USER";

//     // return ResponseEntity.ok(Map.of(
//     // "message", "Login successful",
//     // "role", role,
//     // "id", user.getId()
//     // ));
//     // })
//     // .orElse(ResponseEntity.status(401)
//     // .body(Map.of("error", "Invalid username or password")));
//     // }

//     @RestController
//     @RequestMapping("/api/auth")
//     public class AuthController {

//         @Autowired
//         private JwtUtil jwtUtil;

//         @Autowired
//         private UserRepository userRepository;

//         @PostMapping("/login")
//         public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {

//             String username = loginData.get("username");
//             String password = loginData.get("password");

//             return userRepository.findByUsername(username)
//                     .filter(user -> user.getPassword().equals(password))
//                     .map(user -> {

//                         // Ensure role always exists
//                         String role = (user.getRole() != null) ? user.getRole() : "USER";

//                         // ✅ Generate JWT token
//                         String token = jwtUtil.generateToken(
//                                 user.getUsername(),
//                                 role,
//                                 user.getId());

//                         // Return response
//                         return ResponseEntity.ok(Map.of(
//                                 "message", "Login successful",
//                                 "token", token,
//                                 "role", role,
//                                 "id", user.getId()));
//                     })
//                     .orElse(ResponseEntity.status(401)
//                             .body(Map.of("error", "Invalid username or password")));
//         }
//     }

//     // ✅ Get all users
//     @GetMapping("/all")
//     public ResponseEntity<?> getAllUsers() {
//         return ResponseEntity.ok(userRepository.findAll());
//     }

//     // ✅ Get user by ID
//     @GetMapping("/{id}")
//     public ResponseEntity<?> getUserById(@PathVariable Long id) {
//         return userRepository.findById(id)
//                 .map(ResponseEntity::ok)
//                 .orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Update user
//     @PutMapping("/{id}")
//     public ResponseEntity<?> updateUser(
//             @PathVariable Long id,
//             @RequestBody Map<String, String> updates) {
//         return userRepository.findById(id).map(user -> {

//             if (updates.containsKey("firstName"))
//                 user.setFirstName(updates.get("firstName"));

//             if (updates.containsKey("lastName"))
//                 user.setLastName(updates.get("lastName"));

//             if (updates.containsKey("email"))
//                 user.setEmail(updates.get("email"));

//             if (updates.containsKey("phone"))
//                 user.setPhone(updates.get("phone"));

//             if (updates.containsKey("address"))
//                 user.setAddress(updates.get("address"));

//             if (updates.containsKey("status"))
//                 user.setStatus(updates.get("status"));

//             userRepository.save(user);

//             return ResponseEntity.ok(Map.of("message", "User updated successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Reset password
//     @PutMapping("/{id}/reset-password")
//     public ResponseEntity<?> resetPassword(
//             @PathVariable Long id,
//             @RequestBody Map<String, String> body) {
//         String newPassword = body.get("password");

//         return userRepository.findById(id).map(user -> {
//             user.setPassword(newPassword);
//             userRepository.save(user);
//             return ResponseEntity.ok(Map.of("message", "Password reset successful"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Delete user
//     @DeleteMapping("/{id}")
//     public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//         return userRepository.findById(id).map(user -> {
//             userRepository.delete(user);
//             return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Upload Image
//     @PostMapping("/{id}/upload")
//     public ResponseEntity<?> uploadFile(
//             @PathVariable Long id,
//             @RequestParam("file") MultipartFile file) {
//         return userRepository.findById(id).map(user -> {

//             if (!file.getContentType().startsWith("image/")) {
//                 return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
//             }

//             user.setUploadedImage(true);
//             userRepository.save(user);

//             return ResponseEntity.ok(Map.of("message", "File uploaded successfully"));

//         }).orElse(ResponseEntity.notFound().build());
//     }

//     // ✅ Admin: Add new user
//     @PostMapping("/add")
//     public ResponseEntity<?> addUser(@Valid @RequestBody User user) {

//         if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
//         }

//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
//         }

//         if (user.getRole() == null || user.getRole().isBlank()) {
//             user.setRole("USER");
//         }

//         if (user.getStatus() == null || user.getStatus().isBlank()) {
//             user.setStatus("Active");
//         }

//         userRepository.save(user);

//         return ResponseEntity.ok(Map.of("message", "User added successfully"));
//     }

//     // ✅ Search users (username + status)
//     @GetMapping("/search")
//     public ResponseEntity<?> searchUsers(
//             @RequestParam(required = false) String username,
//             @RequestParam(required = false) String status) {
//         List<User> users;

//         boolean hasUsername = (username != null && !username.trim().isEmpty());
//         boolean hasStatus = (status != null && !status.trim().isEmpty());

//         if (hasUsername && hasStatus) {
//             users = userRepository
//                     .findByUsernameStartingWithIgnoreCaseAndStatusIgnoreCase(username.trim(), status.trim());
//         } else if (hasUsername) {
//             users = userRepository.findByUsernameStartingWithIgnoreCase(username.trim());
//         } else if (hasStatus) {
//             users = userRepository.findByStatusIgnoreCase(status.trim());
//         } else {
//             users = userRepository.findAll();
//         }

//         return ResponseEntity.ok(users);
//     }
// }

//********************************************* */
// package com.example.registration.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;

// import jakarta.validation.Valid;
// import java.util.*;

// @RestController
// @RequestMapping("/api/users")
// @CrossOrigin(origins = "*")
// public class UserController {

//   @Autowired
//   private UserRepository userRepository;

//   // ✅ REGISTER
//   @PostMapping("/register")
//   public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {

//     if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//       return ResponseEntity.badRequest().body(
//           Map.of("error", "Username already exists", "loginLink", "/login.html"));
//     }

//     if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//       return ResponseEntity.badRequest().body(
//           Map.of("error", "Email already exists", "loginLink", "/login.html"));
//     }

//     if (user.getRole() == null || user.getRole().isBlank()) {
//       user.setRole("USER");
//     }

//     if (user.getStatus() == null || user.getStatus().isBlank()) {
//       user.setStatus("Active");
//     }

//     userRepository.save(user);

//     return ResponseEntity.ok(
//         Map.of("message", "Registration successful! You can now login.", "loginLink", "/login.html"));
//   }

//   // ✅ LOGIN
//   @PostMapping("/login")
//   public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginData) {

//     String username = loginData.get("username");
//     String password = loginData.get("password");

//     return userRepository.findByUsername(username)
//         .filter(user -> user.getPassword().equals(password))
//         .map(user -> {

//           String role = (user.getRole() != null) ? user.getRole() : "USER";

//           // 🔥 Generate JWT token
//           String token = jwtUtil.generateToken(user.getUsername(), role, user.getId());

//           return ResponseEntity.ok(Map.of(
//               "message", "Login successful",
//               "token", token,
//               "role", role,
//               "id", user.getId()));
//         })
//         .orElse(ResponseEntity.status(401)
//             .body(Map.of("error", "Invalid username or password")));
//   }

//   // ✅ Get all users
//   @GetMapping("/all")
//   public ResponseEntity<?> getAllUsers() {
//     return ResponseEntity.ok(userRepository.findAll());
//   }

//   // ✅ Get user by ID
//   @GetMapping("/{id}")
//   public ResponseEntity<?> getUserById(@PathVariable Long id) {
//     return userRepository.findById(id)
//         .map(ResponseEntity::ok)
//         .orElse(ResponseEntity.notFound().build());
//   }

//   // ✅ Update user
//   @PutMapping("/{id}")
//   public ResponseEntity<?> updateUser(
//       @PathVariable Long id,
//       @RequestBody Map<String, String> updates) {
//     return userRepository.findById(id).map(user -> {

//       if (updates.containsKey("firstName"))
//         user.setFirstName(updates.get("firstName"));

//       if (updates.containsKey("lastName"))
//         user.setLastName(updates.get("lastName"));

//       if (updates.containsKey("email"))
//         user.setEmail(updates.get("email"));

//       if (updates.containsKey("phone"))
//         user.setPhone(updates.get("phone"));

//       if (updates.containsKey("address"))
//         user.setAddress(updates.get("address"));

//       if (updates.containsKey("status"))
//         user.setStatus(updates.get("status"));

//       userRepository.save(user);

//       return ResponseEntity.ok(Map.of("message", "User updated successfully"));
//     }).orElse(ResponseEntity.notFound().build());
//   }

//   // ✅ Reset password
//   @PutMapping("/{id}/reset-password")
//   public ResponseEntity<?> resetPassword(
//       @PathVariable Long id,
//       @RequestBody Map<String, String> body) {
//     String newPassword = body.get("password");

//     return userRepository.findById(id).map(user -> {
//       user.setPassword(newPassword);
//       userRepository.save(user);
//       return ResponseEntity.ok(Map.of("message", "Password reset successful"));
//     }).orElse(ResponseEntity.notFound().build());
//   }

//   // ✅ Delete user
//   @DeleteMapping("/{id}")
//   public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//     return userRepository.findById(id).map(user -> {
//       userRepository.delete(user);
//       return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
//     }).orElse(ResponseEntity.notFound().build());
//   }

//   // ✅ Upload Image
//   @PostMapping("/{id}/upload")
//   public ResponseEntity<?> uploadFile(
//       @PathVariable Long id,
//       @RequestParam("file") MultipartFile file) {
//     return userRepository.findById(id).map(user -> {

//       if (!file.getContentType().startsWith("image/")) {
//         return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
//       }

//       user.setUploadedImage(true);
//       userRepository.save(user);

//       return ResponseEntity.ok(Map.of("message", "File uploaded successfully"));

//     }).orElse(ResponseEntity.notFound().build());
//   }

//   // ✅ Admin: Add new user
//   @PostMapping("/add")
//   public ResponseEntity<?> addUser(@Valid @RequestBody User user) {

//     if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//       return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
//     }

//     if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//       return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
//     }

//     if (user.getRole() == null || user.getRole().isBlank()) {
//       user.setRole("USER");
//     }

//     if (user.getStatus() == null || user.getStatus().isBlank()) {
//       user.setStatus("Active");
//     }

//     userRepository.save(user);

//     return ResponseEntity.ok(Map.of("message", "User added successfully"));
//   }

//   // ✅ Search users (username + status)
//   @GetMapping("/search")
//   public ResponseEntity<?> searchUsers(
//       @RequestParam(required = false) String username,
//       @RequestParam(required = false) String status) {
//     List<User> users;

//     boolean hasUsername = (username != null && !username.trim().isEmpty());
//     boolean hasStatus = (status != null && !status.trim().isEmpty());

//     if (hasUsername && hasStatus) {
//       users = userRepository
//           .findByUsernameStartingWithIgnoreCaseAndStatusIgnoreCase(username.trim(), status.trim());
//     } else if (hasUsername) {
//       users = userRepository.findByUsernameStartingWithIgnoreCase(username.trim());
//     } else if (hasStatus) {
//       users = userRepository.findByStatusIgnoreCase(status.trim());
//     } else {
//       users = userRepository.findAll();
//     }

//     return ResponseEntity.ok(users);
//   }
// }

package com.example.registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.registration.model.User;
import com.example.registration.repository.UserRepository;

import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
        }

        if (user.getRole() == null || user.getRole().isBlank()) user.setRole("USER");
        if (user.getStatus() == null || user.getStatus().isBlank()) user.setStatus("Active");

        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Registration successful"));
    }

    // ALL USERS
    @GetMapping("/all")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id, 
            @RequestBody Map<String, String> updates) {

        return userRepository.findById(id).map(user -> {

            updates.forEach((key, value) -> {
                switch (key) {
                    case "firstName" -> user.setFirstName(value);
                    case "lastName" -> user.setLastName(value);
                    case "email" -> user.setEmail(value);
                    case "phone" -> user.setPhone(value);
                    case "address" -> user.setAddress(value);
                    case "status" -> user.setStatus(value);
                }
            });

            userRepository.save(user);
            return ResponseEntity.ok(Map.of("message", "User updated successfully"));

        }).orElse(ResponseEntity.notFound().build());
    }

    // RESET PASSWORD
    @PutMapping("/{id}/reset-password")
    public ResponseEntity<?> resetPassword(
            @PathVariable Long id, 
            @RequestBody Map<String, String> body) {

        String newPassword = body.get("password");

        return userRepository.findById(id).map(user -> {
            user.setPassword(newPassword);
            userRepository.save(user);
            return ResponseEntity.ok(Map.of("message", "Password reset successful"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        return userRepository.findById(id).map(user -> {
            userRepository.delete(user);
            return ResponseEntity.ok(Map.of("message", "User deleted successfully"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // UPLOAD PROFILE IMAGE
    @PostMapping("/{id}/upload")
    public ResponseEntity<?> uploadFile(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        return userRepository.findById(id).map(user -> {

            if (!file.getContentType().startsWith("image/")) {
                return ResponseEntity.badRequest().body(Map.of("error", "Only image files allowed"));
            }

            user.setUploadedImage(true);
            userRepository.save(user);

            return ResponseEntity.ok(Map.of("message", "File uploaded successfully"));

        }).orElse(ResponseEntity.notFound().build());
    }

    // SEARCH USERS
    @GetMapping("/search")
    public ResponseEntity<?> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String status) {

        List<User> users;

        boolean hasUsername = username != null && !username.isBlank();
        boolean hasStatus = status != null && !status.isBlank();

        if (hasUsername && hasStatus) {
            users = userRepository.findByUsernameStartingWithIgnoreCaseAndStatusIgnoreCase(username, status);
        } else if (hasUsername) {
            users = userRepository.findByUsernameStartingWithIgnoreCase(username);
        } else if (hasStatus) {
            users = userRepository.findByStatusIgnoreCase(status);
        } else {
            users = userRepository.findAll();
        }

        return ResponseEntity.ok(users);
    }
}
