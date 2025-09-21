package cl.coordinador.interface_port_architecture_springboot.infrastructure.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.coordinador.interface_port_architecture_springboot.application.port.in.CreateUserUseCase;
import cl.coordinador.interface_port_architecture_springboot.application.port.in.GetUserUseCase;
import cl.coordinador.interface_port_architecture_springboot.domain.model.User;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.UserRequest;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.controller.dto.UserResponse;
import cl.coordinador.interface_port_architecture_springboot.infrastructure.mapper.UserMapper;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;


@RestController
@RequestMapping("/users")
@Tag(name = "Users", description = "User management API - Create and retrieve users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserUseCase getUserUseCase;
    private final UserMapper userMapper;

    public UserController(CreateUserUseCase createUserUseCase, GetUserUseCase getUserUseCase, UserMapper userMapper) {
        this.createUserUseCase = createUserUseCase;
        this.getUserUseCase = getUserUseCase;
        this.userMapper = userMapper;
    }

    @PostMapping()
    @Operation(
        summary = "Create a new user",
        description = "Creates a new user with the provided name and last name. Returns the created user with generated ID."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200", 
            description = "User created successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponse.class))
        ),
        @ApiResponse(
            responseCode = "400", 
            description = "Invalid input - name and lastName are required and cannot be blank"
        )
    })
    public UserResponse createUser(
        @Parameter(description = "User details to create", required = true)
        @RequestBody UserRequest userRequest) {
        final User user = userMapper.toDomain(userRequest);
        final User userCreated = createUserUseCase.createUser(user);
        return userMapper.toResponse(userCreated);
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Get user by ID",
        description = "Retrieves a user by their unique identifier."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200", 
            description = "User found",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponse.class))
        ),
        @ApiResponse(
            responseCode = "404", 
            description = "User not found"
        )
    })
    public UserResponse getUserById(
        @Parameter(description = "User ID", required = true, example = "1")
        @PathVariable Long id) {
        final User user = getUserUseCase.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
        return userMapper.toResponse(user);
    }
}
