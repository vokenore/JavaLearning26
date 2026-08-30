package com.vokennore.service;

import com.vokennore.dto.UserCreateDto;
import com.vokennore.dto.UserDto;
import com.vokennore.entity.Role;
import com.vokennore.entity.User;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private UserServiceImpl userService;

    @Test
    void createSavesUserThroughRepository() {
        userService = new UserServiceImpl(userRepository, passwordEncoder);
        User saved = new User(1L, "alice@example.com", "pass", Role.STUDENT);
        when(userRepository.save(any(User.class))).thenReturn(saved);

        UserDto result = userService.create(new UserCreateDto("alice@example.com", "pass", Role.STUDENT));

        assertEquals(1L, result.getUserId());
        assertEquals("alice@example.com", result.getEmail());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void getByIdReturnsDtoWhenFound() {
        userService = new UserServiceImpl(userRepository, passwordEncoder);
        User user = new User(1L, "alice@example.com", "pass", Role.STUDENT);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        UserDto result = userService.getById(1L);

        assertEquals("alice@example.com", result.getEmail());
        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void getByIdThrowsNotFoundWhenMissing() {
        userService = new UserServiceImpl(userRepository, passwordEncoder);
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.getById(99L));
        verify(userRepository, times(1)).findById(99L);
    }

    @Test
    void updateModifiesExistingUser() {
        userService = new UserServiceImpl(userRepository, passwordEncoder);
        User existing = new User(1L, "old@example.com", "pass", Role.STUDENT);
        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.update(existing)).thenReturn(existing);

        UserDto result = userService.update(1L, new UserDto(1L, "new@example.com", Role.MENTOR));

        assertEquals("new@example.com", result.getEmail());
        assertEquals(Role.MENTOR, result.getRole());
        verify(userRepository, times(1)).update(existing);
    }

    @Test
    void deleteCallsRepositoryDeleteById() {
        userService = new UserServiceImpl(userRepository, passwordEncoder);

        userService.delete(5L);

        verify(userRepository, times(1)).deleteById(5L);
        verify(userRepository, never()).deleteById(6L);
    }

    @Test
    void getByRoleDelegatesToRepository() {
        userService = new UserServiceImpl(userRepository, passwordEncoder);
        User mentor = new User(2L, "mentor@example.com", "pass", Role.MENTOR);
        when(userRepository.findByRole(Role.MENTOR)).thenReturn(List.of(mentor));

        List<UserDto> result = userService.getByRole(Role.MENTOR);

        assertEquals(1, result.size());
        verify(userRepository, times(1)).findByRole(Role.MENTOR);
    }
}
