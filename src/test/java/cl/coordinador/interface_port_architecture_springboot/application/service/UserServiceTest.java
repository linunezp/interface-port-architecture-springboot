package cl.coordinador.interface_port_architecture_springboot.application.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import cl.coordinador.interface_port_architecture_springboot.application.port.out.UserRepositoryPort;
import cl.coordinador.interface_port_architecture_springboot.domain.model.User;

class UserServiceTest {

    private UserRepositoryPort repository;
    private UserService service;

    @BeforeEach
    void setUp() {
        repository = mock(UserRepositoryPort.class);
        service = new UserService(repository);
    }

    @Test
    void createUser_happyPath_savesAndReturns() {
        User input = new User(null, "Jane", "Doe");
        User saved = new User(1L, "Jane", "Doe");
        when(repository.save(any())).thenReturn(saved);

        User result = service.createUser(input);

        assertEquals(saved, result);

        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(repository).save(captor.capture());
        assertNull(captor.getValue().id());
        assertEquals("Jane", captor.getValue().name());
        assertEquals("Doe", captor.getValue().lastName());
    }

    @Test
    void createUser_invalid_throwsIllegalArgument() {
        User invalid = new User(null, null, "Doe");
        assertThrows(IllegalArgumentException.class, () -> service.createUser(invalid));
        verify(repository, never()).save(any());
    }

    @Test
    void findById_delegatesToRepository() {
        when(repository.findById(10L)).thenReturn(Optional.of(new User(10L, "A", "B")));
        Optional<User> result = service.findById(10L);
        assertTrue(result.isPresent());
        assertEquals(10L, result.get().id());
    }
}
