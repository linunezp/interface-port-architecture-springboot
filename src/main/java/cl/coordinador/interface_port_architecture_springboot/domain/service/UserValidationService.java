package cl.coordinador.interface_port_architecture_springboot.domain.service;

import cl.coordinador.interface_port_architecture_springboot.domain.model.User;

public class UserValidationService {

    public static boolean isValid(User user) {
        return user.name() != null && user.lastName() != null;
    }
}
