package cl.coordinador.interface_port_architecture_springboot.infrastructure.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Mapping;

import cl.coordinador.interface_port_architecture_springboot.domain.model.User;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.UserRequest;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.UserResponse;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    User toDomain(UserRequest request);
    UserResponse toResponse(User user);
}
