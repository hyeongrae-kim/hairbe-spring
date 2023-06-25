package com.example.hairbackend.domain.user.repository;

import com.example.hairbackend.domain.user.entity.Role;
import com.example.hairbackend.domain.user.entity.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @BeforeEach
    public void setup() {
        User user1 = User.builder()
                .name("sevin1")
                .password("password1")
                .authorities(Role.USER)
                .build();
        entityManager.persist(user1);

        User user2 = User.builder()
                .name("sevin2")
                .password("password2")
                .authorities(Role.ANONYMOUS)
                .build();
        entityManager.persist(user2);
    }

    @AfterEach
    public void cleanup() {
        userRepository.deleteAll();
    }

    @Test
    public void testSaveUser() {
        User user = User.builder()
                .name("yang_sevin")
                .password("password3")
                .authorities(Role.USER)
                .build();
        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals("yang_sevin", savedUser.getName());
        assertEquals("password3", savedUser.getPassword());
        assertEquals(Role.USER, savedUser.getAuthorities());
    }

    @Test
    public void testFindById_ExistingUser_ReturnsUser() {
        Long userId = userRepository.findByName("sevin1").orElseThrow().getId();
        Optional<User> optionalUser = userRepository.findById(userId);
        User user = optionalUser.get();

        assertTrue(optionalUser.isPresent());
        assertEquals("sevin1", user.getName());
        assertEquals("password1", user.getPassword());
        assertEquals(Role.USER, user.getAuthorities());
    }

    @Test
    public void testFindAll_ReturnsAllUsers() {
        List<User> userList = userRepository.findAll();
        assertEquals(2, userList.size());
    }

    @Test
    public void testUpdateUser() {
        User user = userRepository.findByName("sevin2").orElseThrow();
        user.updatePassword("newPassword");
        User updatedUser = userRepository.save(user);

        assertEquals("newPassword", updatedUser.getPassword());
    }
}