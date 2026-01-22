// package com.example.registration.repository;

// import org.springframework.data.jpa.repository.JpaRepository;
// import com.example.registration.model.User;
// import java.util.Optional;

// public interface UserRepository extends JpaRepository<User, Long> {
//     Optional<User> findByUsername(String username);

//     Optional<User> findByEmail(String email);
// }

package com.example.registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.registration.model.User;
import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    // 🔍 Search Methods
    List<User> findByUsernameStartingWithIgnoreCase(String username);

    List<User> findByStatusIgnoreCase(String status);

    List<User> findByUsernameStartingWithIgnoreCaseAndStatusIgnoreCase(String username, String status);
}
