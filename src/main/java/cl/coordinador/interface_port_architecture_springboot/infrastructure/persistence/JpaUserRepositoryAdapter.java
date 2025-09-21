package cl.coordinador.interface_port_architecture_springboot.infrastructure.persistence;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import cl.coordinador.interface_port_architecture_springboot.application.port.out.UserRepositoryPort;
import cl.coordinador.interface_port_architecture_springboot.domain.model.User;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.mapper.UserPersistenceMapper;

@Repository
public class JpaUserRepositoryAdapter implements UserRepositoryPort {
    private final SpringDataUserRepository jpaUserRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    public JpaUserRepositoryAdapter(SpringDataUserRepository jpaUserRepository, UserPersistenceMapper userPersistenceMapper) {
        this.jpaUserRepository = jpaUserRepository;
        this.userPersistenceMapper = userPersistenceMapper;
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = userPersistenceMapper.toEntity(user);
        final UserEntity savedEntity = jpaUserRepository.save(userEntity);
        return userPersistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaUserRepository.findById(id).map(userPersistenceMapper::toDomain);
    }
}
