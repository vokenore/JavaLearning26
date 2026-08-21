package com.vokennore.service;

import com.vokennore.dto.UserProfileDto;
import com.vokennore.entity.Role;
import com.vokennore.entity.User;
import com.vokennore.entity.UserProfile;
import com.vokennore.exception.NotFoundException;
import com.vokennore.repository.UserProfileRepository;
import com.vokennore.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserProfileServiceImplTest {

    @Mock
    private UserProfileRepository userProfileRepository;

    @Mock
    private UserRepository userRepository;

    private UserProfileServiceImpl userProfileService;

    @Test
    void createUsesUserReferenceAndSavesProfile() throws Exception {
        userProfileService = new UserProfileServiceImpl(userProfileRepository, userRepository);
        User user = new User(1L, "alice@example.com", "pass", Role.STUDENT);
        UserProfile saved = new UserProfile(user, "avatar.png", "111", "Alice", "Smith");
        setId(saved, 40L);
        when(userRepository.getReference(1L)).thenReturn(user);
        when(userProfileRepository.save(any(UserProfile.class))).thenReturn(saved);

        UserProfileDto result = userProfileService.create(new UserProfileDto(null, 1L, "avatar.png", "111", "Alice", "Smith"));

        assertEquals(40L, result.getId());
        verify(userRepository, times(1)).getReference(1L);
        verify(userProfileRepository, times(1)).save(any(UserProfile.class));
    }

    @Test
    void getByIdThrowsNotFoundWhenMissing() {
        userProfileService = new UserProfileServiceImpl(userProfileRepository, userRepository);
        when(userProfileRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userProfileService.getById(99L));
        verify(userProfileRepository, times(1)).findById(99L);
    }

    @Test
    void deleteCallsRepositoryDeleteById() {
        userProfileService = new UserProfileServiceImpl(userProfileRepository, userRepository);

        userProfileService.delete(9L);

        verify(userProfileRepository, times(1)).deleteById(9L);
    }

    private void setId(UserProfile profile, Long id) throws Exception {
        Field field = UserProfile.class.getDeclaredField("id");
        field.setAccessible(true);
        field.set(profile, id);
    }
}
