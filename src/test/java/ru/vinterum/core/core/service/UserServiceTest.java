package startup.tisketsytem.core.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import startup.tisketsytem.core.entity.Role;
import startup.tisketsytem.core.entity.User;
import startup.tisketsytem.core.exception.UserNotFoundException;
import startup.tisketsytem.core.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(UUID.randomUUID())
                .email("test@example.com")
                .password("encodedPassword")
                .role(Role.USER)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Test
    void getById_WhenUserExists_ShouldReturnUser() {
        when(repository.findById(testUser.getId())).thenReturn(Optional.of(testUser));

        User result = userService.getById(testUser.getId());

        assertNotNull(result);
        assertEquals(testUser.getId(), result.getId());
        assertEquals(testUser.getEmail(), result.getEmail());
        verify(repository, times(1)).findById(testUser.getId());
    }

    @Test
    void getById_WhenUserNotExists_ShouldThrowException() {
        UUID nonExistentId = UUID.randomUUID();
        when(repository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getById(nonExistentId));
        verify(repository, times(1)).findById(nonExistentId);
    }

    @Test
    void findById_WhenUserExists_ShouldReturnOptional() {
        when(repository.findById(testUser.getId())).thenReturn(Optional.of(testUser));

        Optional<User> result = userService.findById(testUser.getId());

        assertTrue(result.isPresent());
        assertEquals(testUser.getId(), result.get().getId());
        verify(repository, times(1)).findById(testUser.getId());
    }

    @Test
    void findById_WhenUserNotExists_ShouldReturnEmpty() {
        UUID nonExistentId = UUID.randomUUID();
        when(repository.findById(nonExistentId)).thenReturn(Optional.empty());

        Optional<User> result = userService.findById(nonExistentId);

        assertTrue(result.isEmpty());
        verify(repository, times(1)).findById(nonExistentId);
    }

    @Test
    void findByEmail_WhenUserExists_ShouldReturnOptional() {
        when(repository.findByEmail(testUser.getEmail())).thenReturn(Optional.of(testUser));

        Optional<User> result = userService.findByEmail(testUser.getEmail());

        assertTrue(result.isPresent());
        assertEquals(testUser.getEmail(), result.get().getEmail());
        verify(repository, times(1)).findByEmail(testUser.getEmail());
    }

    @Test
    void save_ShouldReturnSavedUser() {
        when(repository.save(any(User.class))).thenReturn(testUser);

        User result = userService.save(testUser);

        assertNotNull(result);
        assertEquals(testUser.getId(), result.getId());
        verify(repository, times(1)).save(testUser);
    }
}
