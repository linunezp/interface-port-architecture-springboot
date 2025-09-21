package cl.coordinador.interface_port_architecture_springboot.infrastructure.controller;

import cl.coordinador.interface_port_architecture_springboot.application.service.HealthCheckService;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.HealthCheckResponse;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.HealthCheckResponse.ComponentHealth;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HealthCheckController.class)
class HealthCheckControllerTest {

    @Autowired
    private MockMvc mockMvc;
    
    @MockitoBean
    private HealthCheckService healthCheckService;
    
    @Test
    void health_ShouldReturn200_WhenAllComponentsAreHealthy() throws Exception {
        // Given
        Map<String, ComponentHealth> components = Map.of(
            "application", new ComponentHealth("UP", "Application is running"),
            "database", new ComponentHealth("UP", "Database connection is healthy")
        );
        HealthCheckResponse healthyResponse = HealthCheckResponse.healthy(components);
        
        when(healthCheckService.checkHealth()).thenReturn(healthyResponse);
        
        // When & Then
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.components.application.status").value("UP"))
                .andExpect(jsonPath("$.components.application.message").value("Application is running"))
                .andExpect(jsonPath("$.components.database.status").value("UP"))
                .andExpect(jsonPath("$.components.database.message").value("Database connection is healthy"));
    }
    
    @Test
    void health_ShouldReturn503_WhenSomeComponentsAreUnhealthy() throws Exception {
        // Given
        Map<String, ComponentHealth> components = Map.of(
            "application", new ComponentHealth("UP", "Application is running"),
            "database", new ComponentHealth("DOWN", "Database connection failed")
        );
        HealthCheckResponse unhealthyResponse = HealthCheckResponse.unhealthy(components);
        
        when(healthCheckService.checkHealth()).thenReturn(unhealthyResponse);
        
        // When & Then
        mockMvc.perform(get("/health"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value("DOWN"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.components.application.status").value("UP"))
                .andExpect(jsonPath("$.components.application.message").value("Application is running"))
                .andExpect(jsonPath("$.components.database.status").value("DOWN"))
                .andExpect(jsonPath("$.components.database.message").value("Database connection failed"));
    }
}