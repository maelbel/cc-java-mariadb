package com.dawan.medical_api.controller;

import com.dawan.medical_api.dto.LoginRequest;
import com.dawan.medical_api.dto.LoginResponse;
import com.dawan.medical_api.dto.MeResponse;
import com.dawan.medical_api.entity.User;
import com.dawan.medical_api.repository.UserRepository;
import com.dawan.medical_api.service.AuthService;
import com.dawan.medical_api.exception.NotFoundException;
import com.dawan.medical_api.dto.RegisterRequest;
import com.dawan.medical_api.dto.RegisterResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@Tag(name = "Authentication", description = "Endpoints for user authentication and token management")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    /**
     * Constructs a new AuthController.
     *
     * @param authService    The service for authentication and user management.
     * @param userRepository The repository for user data.
     */
    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("login")
    @Operation(summary = "Authenticate and obtain JWT token", description = "Provide username and password to get a JWT token.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Authentication successful",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = LoginResponse.class),
                            examples = @ExampleObject(value = "{ \"token\": \"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...\" }"))),
            @ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("register")
    @Operation(summary = "Registers a new user.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "User registered successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid user data")
            })
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest req) {
        User newUser = new User();
        newUser.setUsername(req.getUsername());
        newUser.setPassword(req.getPassword());
        newUser.setRoles(req.getRoles());
        User registeredUser = authService.register(newUser);
        RegisterResponse resp = new RegisterResponse(registeredUser.getId(), registeredUser.getUsername());
        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }

    /**
     * Return information about the currently authenticated user.
     * This endpoint is protected by the JWT filter; it reads the username
     * from the SecurityContext and returns a small DTO with id and username.
     */
    @Operation(summary = "Get current user info", description = "Returns the id and username decoded from the JWT token.")
    @GetMapping("me")
    public ResponseEntity<MeResponse> me(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    User user = userRepository.findByUsername(authentication.getName())
        .orElseThrow(() -> new NotFoundException("Authenticated user not found in database"));
        MeResponse meResponse = new MeResponse(user.getId(), user.getUsername(), user.getRoles());
        return ResponseEntity.ok(meResponse);
    }
}
