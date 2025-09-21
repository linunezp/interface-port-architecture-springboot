package cl.coordinador.interface_port_architecture_springboot.application.port.in;

import cl.coordinador.interface_port_architecture_springboot.domain.model.User;

public interface CreateUserUseCase {
    User createUser(User user);
}
