package cl.coordinador.interface_port_architecture_springboot.application.service;

import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.HealthCheckResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HealthCheckServiceTest {

    @Mock
    private DataSource dataSource;
    
    @Mock
    private Connection connection;
    
    private HealthCheckService healthCheckService;
    
    @BeforeEach
    void setUp() {
        healthCheckService = new HealthCheckService(dataSource);
    }
    
    @Test
    void checkHealth_ShouldReturnHealthyStatus_WhenAllComponentsAreUp() throws SQLException {
        // Given
        when(dataSource.getConnection()).thenReturn(connection);
        when(connection.isValid(5)).thenReturn(true);
        
        // When
        HealthCheckResponse response = healthCheckService.checkHealth();
        
        // Then
        assertEquals("UP", response.status());
        assertNotNull(response.timestamp());
        assertEquals(2, response.components().size());
        
        assertEquals("UP", response.components().get("application").status());
        assertEquals("Application is running", response.components().get("application").message());
        
        assertEquals("UP", response.components().get("database").status());
        assertEquals("Database connection is healthy", response.components().get("database").message());
        
        verify(dataSource).getConnection();
        verify(connection).isValid(5);
        verify(connection).close();
    }
    
    @Test
    void checkHealth_ShouldReturnUnhealthyStatus_WhenDatabaseIsDown() throws SQLException {
        // Given
        when(dataSource.getConnection()).thenReturn(connection);
        when(connection.isValid(5)).thenReturn(false);
        
        // When
        HealthCheckResponse response = healthCheckService.checkHealth();
        
        // Then
        assertEquals("DOWN", response.status());
        assertNotNull(response.timestamp());
        assertEquals(2, response.components().size());
        
        assertEquals("UP", response.components().get("application").status());
        assertEquals("DOWN", response.components().get("database").status());
        assertEquals("Database connection is not valid", response.components().get("database").message());
        
        verify(dataSource).getConnection();
        verify(connection).isValid(5);
        verify(connection).close();
    }
    
    @Test
    void checkHealth_ShouldReturnUnhealthyStatus_WhenDatabaseConnectionFails() throws SQLException {
        // Given
        SQLException sqlException = new SQLException("Connection refused");
        when(dataSource.getConnection()).thenThrow(sqlException);
        
        // When
        HealthCheckResponse response = healthCheckService.checkHealth();
        
        // Then
        assertEquals("DOWN", response.status());
        assertNotNull(response.timestamp());
        assertEquals(2, response.components().size());
        
        assertEquals("UP", response.components().get("application").status());
        assertEquals("DOWN", response.components().get("database").status());
        assertTrue(response.components().get("database").message().contains("Connection refused"));
        
        verify(dataSource).getConnection();
    }
}