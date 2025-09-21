package cl.coordinador.interface_port_architecture_springboot.infrastructure.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import cl.coordinador.interface_port_architecture_springboot.domain.model.User;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.persistence.UserEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserPersistenceMapper {
    UserEntity toEntity(User user);
    User toDomain(UserEntity entity);
}
 