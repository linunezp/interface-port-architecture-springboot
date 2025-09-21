package cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto;

import java.time.LocalDateTime;
import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Health check response with overall status and component details")
public record HealthCheckResponse(
    @Schema(description = "Overall health status", example = "UP", allowableValues = {"UP", "DOWN"})
    String status,
    
    @Schema(description = "Timestamp when health check was performed", example = "2025-09-20T21:05:36")
    LocalDateTime timestamp,
    
    @Schema(description = "Individual component health status")
    Map<String, ComponentHealth> components
) {
    
    @Schema(description = "Individual component health information")
    public record ComponentHealth(
        @Schema(description = "Component status", example = "UP", allowableValues = {"UP", "DOWN"})
        String status,
        
        @Schema(description = "Component status message", example = "Database connection is healthy")
        String message
    ) {}
    
    public static HealthCheckResponse healthy(Map<String, ComponentHealth> components) {
        return new HealthCheckResponse("UP", LocalDateTime.now(), components);
    }
    
    public static HealthCheckResponse unhealthy(Map<String, ComponentHealth> components) {
        return new HealthCheckResponse("DOWN", LocalDateTime.now(), components);
    }
}