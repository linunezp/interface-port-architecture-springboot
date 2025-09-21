package cl.coordinador.interface_port_architecture_springboot.infrastructure.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import cl.coordinador.interface_port_architecture_springboot.application.port.in.CreateUserUseCase;
import cl.coordinador.interface_port_architecture_springboot.application.port.in.GetUserUseCase;
import cl.coordinador.interface_port_architecture_springboot.domain.model.User;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.mapper.UserMapper;
import org.mapstruct.factory.Mappers;

class UserControllerTest {

    private MockMvc mockMvc;
    private CreateUserUseCase createUserUseCase;
    private GetUserUseCase getUserUseCase;

    @BeforeEach
    void setup() {
        createUserUseCase = mock(CreateUserUseCase.class);
        getUserUseCase = mock(GetUserUseCase.class);
    UserMapper mapper = Mappers.getMapper(UserMapper.class);
        UserController controller = new UserController(createUserUseCase, getUserUseCase, mapper);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void createUser_returns201_andBody() throws Exception {
        User created = new User(100L, "Mia", "Lopez");
        when(createUserUseCase.createUser(any())).thenReturn(created);

    mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Mia\",\"lastName\":\"Lopez\"}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(100))
            .andExpect(jsonPath("$.name").value("Mia"))
            .andExpect(jsonPath("$.lastName").value("Lopez"));

        verify(createUserUseCase).createUser(new User(null, "Mia", "Lopez"));
    }

    @Test
    void getUserById_found_returns200() throws Exception {
        when(getUserUseCase.findById(5L)).thenReturn(Optional.of(new User(5L, "Ana", "Perez")));

        mockMvc.perform(get("/users/5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(5))
            .andExpect(jsonPath("$.name").value("Ana"))
            .andExpect(jsonPath("$.lastName").value("Perez"));
    }
}
