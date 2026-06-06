package com.storerating.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("User Entity Tests")
class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
    }

    @Test
    @DisplayName("Should create user with default constructor")
    void testUserDefaultConstructor() {
        User newUser = new User();
        assertNotNull(newUser);
    }

    @Test
    @DisplayName("Should set and get user ID")
    void testUserSetGetId() {
        user.setId(1L);
        assertEquals(1L, user.getId());
    }

    @Test
    @DisplayName("Should set and get user name")
    void testUserSetGetName() {
        user.setName("John Doe");
        assertEquals("John Doe", user.getName());
    }

    @Test
    @DisplayName("Should set and get user email")
    void testUserSetGetEmail() {
        user.setEmail("john@example.com");
        assertEquals("john@example.com", user.getEmail());
    }

    @Test
    @DisplayName("Should set and get user address")
    void testUserSetGetAddress() {
        user.setAddress("123 Main Street");
        assertEquals("123 Main Street", user.getAddress());
    }

    @Test
    @DisplayName("Should set and get user password")
    void testUserSetGetPassword() {
        user.setPassword("encodedPassword123");
        assertEquals("encodedPassword123", user.getPassword());
    }

    @Test
    @DisplayName("Should set and get user role")
    void testUserSetGetRole() {
        user.setRole(User.Role.ADMIN);
        assertEquals(User.Role.ADMIN, user.getRole());
    }

    @Test
    @DisplayName("Should handle USER role")
    void testUserRoleUser() {
        user.setRole(User.Role.USER);
        assertEquals(User.Role.USER, user.getRole());
    }

    @Test
    @DisplayName("Should handle STORE_OWNER role")
    void testUserRoleStoreOwner() {
        user.setRole(User.Role.STORE_OWNER);
        assertEquals(User.Role.STORE_OWNER, user.getRole());
    }

    @Test
    @DisplayName("Should initialize with all properties")
    void testUserWithAllProperties() {
        user.setId(1L);
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setAddress("789 Test Ave");
        user.setPassword("pass123");
        user.setRole(User.Role.USER);

        assertEquals(1L, user.getId());
        assertEquals("Test User", user.getName());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("789 Test Ave", user.getAddress());
        assertEquals("pass123", user.getPassword());
        assertEquals(User.Role.USER, user.getRole());
    }
}
