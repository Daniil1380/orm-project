package com.daniil.ormproject.service;

import com.daniil.ormproject.entity.User;
import com.daniil.ormproject.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testCreateUser() {
        User user = new User();
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setRole("STUDENT");

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals("Test User", savedUser.getName());
        assertEquals("test@example.com", savedUser.getEmail());
    }

    @Test
    void testFindUserByEmail() {
        User user = new User();
        user.setName("Email User");
        user.setEmail("email@example.com");
        user.setRole("STUDENT");

        userRepository.save(user);

        User found = userRepository.findByEmail("email@example.com").orElse(null);
        assertNotNull(found);
        assertEquals("Email User", found.getName());
    }
}
