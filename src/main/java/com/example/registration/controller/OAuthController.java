// package com.example.registration.controller;

// import com.example.registration.model.User;
// import com.example.registration.repository.UserRepository;
// import org.springframework.security.core.Authentication;
// import org.springframework.security.oauth2.core.user.OAuth2User;
// import org.springframework.stereotype.Controller;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.servlet.view.RedirectView;

// import java.util.Optional;
// import java.util.UUID;

// @Controller
// public class OAuthController {

// private final UserRepository userRepository;

// public OAuthController(UserRepository userRepository) {
// this.userRepository = userRepository;
// }

// @GetMapping("/oauth2/success")
// public RedirectView oauth2Success(Authentication authentication) {
// try {
// OAuth2User oauthUser = (OAuth2User) authentication.getPrincipal();
// String email = oauthUser.getAttribute("email");
// String name = oauthUser.getAttribute("name");

// if (email == null || email.isEmpty()) {
// System.out.println("⚠️ Google did not return an email.");
// return new RedirectView("/login.html?error=no_email");
// }

// Optional<User> existingUserOpt = userRepository.findByEmail(email);
// User user;

// if (existingUserOpt.isPresent()) {
// user = existingUserOpt.get();
// } else {
// // --- Safely parse firstName and lastName ---
// String firstName = "Google";
// String lastName = "User";

// if (name != null && !name.isEmpty()) {
// String[] parts = name.split(" ", 2);
// firstName = parts[0].replaceAll("[^a-zA-Z\\-']", "");
// if (parts.length > 1) {
// lastName = parts[1].replaceAll("[^a-zA-Z\\-']", "");
// }
// }

// user = new User();
// user.setUsername(email); // username = email
// user.setEmail(email);
// user.setFirstName(firstName);
// user.setLastName(lastName);
// user.setPassword(UUID.randomUUID().toString()); // random password
// user.setPhone("0000000000"); // default placeholder
// user.setRole(email.endsWith("@admin.com") ? "ADMIN" : "USER");
// user.setUploadedImage(false);

// // --- Save safely and log errors ---
// try {
// userRepository.save(user);
// } catch (Exception e) {
// e.printStackTrace();
// return new RedirectView("/login.html?error=oauth_failed");
// }
// }

// System.out.println("✅ OAuth2 login success for: " + user.getEmail());

// // --- Redirect based on role ---
// String redirectUrl = user.getRole().equalsIgnoreCase("ADMIN")
// ? "/dashboard.html?role=ADMIN&id=" + user.getId()
// : "/dashboard.html?role=USER&id=" + user.getId();

// return new RedirectView(redirectUrl);

// } catch (Exception e) {
// e.printStackTrace();
// return new RedirectView("/login.html?error=oauth_failed");
// }
// }
// }
