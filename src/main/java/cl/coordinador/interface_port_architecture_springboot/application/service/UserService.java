package cl.coordinador.interface_port_architecture_springboot.application.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.coordinador.interface_port_architecture_springboot.application.port.in.CreateUserUseCase;
import cl.coordinador.interface_port_architecture_springboot.application.port.in.GetUserUseCase;
import cl.coordinador.interface_port_architecture_springboot.application.port.out.UserRepositoryPort;
import cl.coordinador.interface_port_architecture_springboot.domain.model.User;
import cl.coordinador.interface_port_architecture_springboot.domain.service.UserValidationService;

@Service
public class UserService implements CreateUserUseCase, GetUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public UserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User createUser(User user) {
        if (!UserValidationService.isValid(user)) {
            throw new IllegalArgumentException("Invalid user data");
        }
        return userRepositoryPort.save(user);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepositoryPort.findById(id);
    }
}
