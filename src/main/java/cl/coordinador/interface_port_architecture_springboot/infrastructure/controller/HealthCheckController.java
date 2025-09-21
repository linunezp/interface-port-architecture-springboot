package cl.coordinador.interface_port_architecture_springboot.infrastructure.controller;

import cl.coordinador.interface_port_architecture_springboot.application.service.HealthCheckService;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.HealthCheckResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@RestController
@RequestMapping("/health")
@Tag(name = "Health Check", description = "Application and database health monitoring")
public class HealthCheckController {
    
    private final HealthCheckService healthCheckService;
    
    public HealthCheckController(HealthCheckService healthCheckService) {
        this.healthCheckService = healthCheckService;
    }
    
    @GetMapping
    @Operation(
        summary = "Check application health",
        description = "Performs health checks on application components including database connectivity. Returns overall status and detailed component status."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200", 
            description = "All components are healthy",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = HealthCheckResponse.class))
        ),
        @ApiResponse(
            responseCode = "503", 
            description = "One or more components are unhealthy",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = HealthCheckResponse.class))
        )
    })
    public ResponseEntity<HealthCheckResponse> health() {
        HealthCheckResponse healthCheck = healthCheckService.checkHealth();
        
        // Return 200 OK for UP status, 503 Service Unavailable for DOWN status
        if ("UP".equals(healthCheck.status())) {
            return ResponseEntity.ok(healthCheck);
        } else {
            return ResponseEntity.status(503).body(healthCheck);
        }
    }
}