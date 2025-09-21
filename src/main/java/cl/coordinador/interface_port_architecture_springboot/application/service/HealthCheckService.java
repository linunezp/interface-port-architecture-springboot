package cl.coordinador.interface_port_architecture_springboot.application.service;

import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.HealthCheckResponse;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.HealthCheckResponse.ComponentHealth;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Service
public class HealthCheckService {
    
    private final DataSource dataSource;
    
    public HealthCheckService(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    public HealthCheckResponse checkHealth() {
        Map<String, ComponentHealth> components = new HashMap<>();
        
        // Check application status
        components.put("application", checkApplication());
        
        // Check database connectivity
        components.put("database", checkDatabase());
        
        // Determine overall health
        boolean allHealthy = components.values().stream()
                .allMatch(component -> "UP".equals(component.status()));
        
        return allHealthy 
            ? HealthCheckResponse.healthy(components)
            : HealthCheckResponse.unhealthy(components);
    }
    
    private ComponentHealth checkApplication() {
        try {
            // Simple application health check
            return new ComponentHealth("UP", "Application is running");
        } catch (Exception e) {
            return new ComponentHealth("DOWN", "Application error: " + e.getMessage());
        }
    }
    
    private ComponentHealth checkDatabase() {
        try (Connection connection = dataSource.getConnection()) {
            // Test database connectivity with a simple query
            if (connection.isValid(5)) {
                return new ComponentHealth("UP", "Database connection is healthy");
            } else {
                return new ComponentHealth("DOWN", "Database connection is not valid");
            }
        } catch (SQLException e) {
            return new ComponentHealth("DOWN", "Database connection failed: " + e.getMessage());
        }
    }
}