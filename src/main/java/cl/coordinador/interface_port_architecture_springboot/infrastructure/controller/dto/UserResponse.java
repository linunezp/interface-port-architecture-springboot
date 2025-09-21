package cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "User information response")
public record UserResponse(
    @Schema(description = "Unique user identifier", example = "1")
    Long id, 
    
    @Schema(description = "User's first name", example = "John")
    String name, 
    
    @Schema(description = "User's last name", example = "Doe")
    String lastName
) {

}
