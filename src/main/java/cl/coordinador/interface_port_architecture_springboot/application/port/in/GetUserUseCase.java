package cl.coordinador.interface_port_architecture_springboot.application.port.in;

import java.util.Optional;

import cl.coordinador.interface_port_architecture_springboot.domain.model.User;

public interface GetUserUseCase {

    Optional<User> findById(Long id);
}
