package com.storerating.service;

import com.storerating.dto.*;
import com.storerating.entity.User;
import com.storerating.repository.UserRepository;
import com.storerating.security.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AuthService Tests")
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private UserDetailsService userDetailsService;

    @InjectMocks
    private AuthService authService;

    private User testUser;
    private LoginRequest loginRequest;
    private RegisterRequest registerRequest;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setPassword("encodedPassword123");
        testUser.setAddress("123 Test Street");
        testUser.setRole(User.Role.USER);

        loginRequest = new LoginRequest();
        loginRequest.setEmail("test@example.com");
        loginRequest.setPassword("plainPassword");

        registerRequest = new RegisterRequest();
        registerRequest.setName("New User");
        registerRequest.setEmail("newuser@example.com");
        registerRequest.setPassword("password123");
        registerRequest.setAddress("456 New Street");
    }

    @Test
    @DisplayName("Should successfully login with valid credentials")
    void testLoginSuccess() {
        UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                .username("test@example.com")
                .password("plainPassword")
                .roles("USER")
                .build();

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(null);
        when(userDetailsService.loadUserByUsername("test@example.com"))
                .thenReturn(userDetails);
        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(testUser));
        when(jwtUtil.generateToken(userDetails))
                .thenReturn("jwtToken123");

        LoginResponse response = authService.login(loginRequest);

        assertNotNull(response);
        assertEquals("jwtToken123", response.getToken());
        assertEquals("USER", response.getRole());
        assertEquals(1L, response.getUserId());
        assertEquals("Test User", response.getName());
    }

    @Test
    @DisplayName("Should throw exception for invalid credentials during login")
    void testLoginWithInvalidCredentials() {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Bad credentials"));

        assertNotNull(assertThrows(BadCredentialsException.class, () -> authService.login(loginRequest)));
    }

    @Test
    @DisplayName("Should successfully register new user")
    void testRegisterSuccess() {
        when(userRepository.existsByEmail("newuser@example.com"))
                .thenReturn(false);
        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        authService.register(registerRequest);

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    @DisplayName("Should throw exception when registering with existing email")
    void testRegisterWithExistingEmail() {
        when(userRepository.existsByEmail("newuser@example.com"))
                .thenReturn(true);

        assertNotNull(assertThrows(RuntimeException.class, () -> authService.register(registerRequest)));
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    @DisplayName("Should successfully change password with correct old password")
    void testChangePasswordSuccess() {
        ChangePasswordRequest changeRequest = new ChangePasswordRequest();
        changeRequest.setOldPassword("plainPassword");
        changeRequest.setNewPassword("newPassword123");

        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("plainPassword", "encodedPassword123"))
                .thenReturn(true);
        when(passwordEncoder.encode("newPassword123"))
                .thenReturn("newEncodedPassword");

        authService.changePassword("test@example.com", changeRequest);

        verify(userRepository, times(1)).save(any());
        assertEquals("newEncodedPassword", testUser.getPassword());
    }

    @Test
    @DisplayName("Should throw exception when old password is incorrect")
    void testChangePasswordWithIncorrectOldPassword() {
        ChangePasswordRequest changeRequest = new ChangePasswordRequest();
        changeRequest.setOldPassword("wrongPassword");
        changeRequest.setNewPassword("newPassword123");

        when(userRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("wrongPassword", "encodedPassword123"))
                .thenReturn(false);

        assertNotNull(assertThrows(RuntimeException.class, () -> authService.changePassword("test@example.com", changeRequest)));
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    @DisplayName("Should throw exception when user not found during password change")
    void testChangePasswordWithUserNotFound() {
        ChangePasswordRequest changeRequest = new ChangePasswordRequest();
        changeRequest.setOldPassword("plainPassword");
        changeRequest.setNewPassword("newPassword123");

        when(userRepository.findByEmail("nonexistent@example.com"))
                .thenReturn(Optional.empty());

        assertNotNull(assertThrows(RuntimeException.class, () -> authService.changePassword("nonexistent@example.com", changeRequest)));
    }

    @Test
    @DisplayName("Should handle registration with all required fields")
    void testRegisterWithValidData() {
        when(userRepository.existsByEmail("newuser@example.com"))
                .thenReturn(false);
        when(passwordEncoder.encode("password123"))
                .thenReturn("encoded");

        authService.register(registerRequest);

        verify(userRepository).save(argThat(user ->
                user.getName().equals("New User") &&
                user.getEmail().equals("newuser@example.com") &&
                user.getAddress().equals("456 New Street") &&
                user.getRole() == User.Role.USER
        ));
    }
}
