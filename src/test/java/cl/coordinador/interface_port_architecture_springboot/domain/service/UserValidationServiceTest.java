package cl.coordinador.interface_port_architecture_springboot.domain.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import cl.coordinador.interface_port_architecture_springboot.domain.model.User;

class UserValidationServiceTest {

    @Test
    void isValid_returnsTrue_whenNameAndLastNamePresent() {
        User user = new User(null, "John", "Doe");
        assertTrue(UserValidationService.isValid(user));
    }

    @Test
    void isValid_returnsFalse_whenNameIsNull() {
        User user = new User(null, null, "Doe");
        assertFalse(UserValidationService.isValid(user));
    }

    @Test
    void isValid_returnsFalse_whenLastNameIsNull() {
        User user = new User(null, "John", null);
        assertFalse(UserValidationService.isValid(user));
    }
}
