package com.user.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.user.exceptionhandler.UserNotFoundException;
import com.user.model.User;
import com.user.repo.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllUsers() {
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("Alice");
        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("Bob");

        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2));

        List<User> users = userService.getAllUsers();
        assertEquals(2, users.size());
        verify(userRepository).findAll();
    }

    @Test
    void testCreateUser() {
        User user = new User();
        user.setUsername("Charlie");

        User savedUser = new User();
        savedUser.setId(10L);
        savedUser.setUsername("Charlie");

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = userService.createUser(user);
        assertNotNull(result.getId());
        assertEquals("Charlie", result.getUsername());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testGetUserByIdFound() {
        User user = new User();
        user.setId(5L);
        user.setUsername("David");

        when(userRepository.findById(5L)).thenReturn(Optional.of(user));

        User result = userService.getUserById(5L);
        assertEquals(5L, result.getId());
        assertEquals("David", result.getUsername());
        verify(userRepository).findById(5L);
    }

    @Test
    void testGetUserByIdNotFound() {
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getUserById(999L));
        verify(userRepository).findById(999L);
    }

    @Test
    void testDeleteUser() {
        Long userId = 3L;
        doNothing().when(userRepository).deleteById(userId);

        userService.deleteUser(userId);

        verify(userRepository).deleteById(userId);
    }
}
