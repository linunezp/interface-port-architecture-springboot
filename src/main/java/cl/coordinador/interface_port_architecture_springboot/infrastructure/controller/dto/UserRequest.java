package cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "User creation request")
public record UserRequest(
    @Schema(description = "User's first name", example = "John", required = true)
    String name, 
    
    @Schema(description = "User's last name", example = "Doe", required = true)
    String lastName
) {

}
