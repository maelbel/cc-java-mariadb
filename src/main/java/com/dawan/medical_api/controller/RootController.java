package com.dawan.medical_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * A tiny controller that exposes a root (/) endpoint used as a health/landing page.
 *
 * This controller is annotated with OpenAPI annotations so the endpoint appears in
 * the generated Swagger UI with a short description and an example response.
 */
@RestController
@Tag(name = "Root", description = "Application root and health endpoints")
public class RootController {

    @Operation(summary = "Root landing page", description = "Returns a short informational message about the API and where to find documentation.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successful response",
            content = @Content(mediaType = "text/plain", schema = @Schema(implementation = String.class, example = "Medical API is running. See /api/... or /swagger-ui/index.html for documentation.")))
    })
    @GetMapping()
    public String home() {
        return "Medical API is running. See /api/... or /swagger-ui/index.html for documentation.";
    }
}