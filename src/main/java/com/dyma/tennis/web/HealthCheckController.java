package com.dyma.tennis.web;

import com.dyma.tennis.HealthCheck;
import com.dyma.tennis.services.HealthCheckService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Health check controller")
@RestController
public class HealthCheckController {
    @Autowired
    private HealthCheckService healthCheckService;

    @Operation(summary = "Returns application status", description = "Returns application status")
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200", description = "Health status with some status",
            content = {
                @Content(mediaType = "application/json", schema = @Schema(implementation = HealthCheck.class))
            }
        )
    })
    @GetMapping("/healthCheck")
    public HealthCheck healthCheck() {
        return healthCheckService.healthCheck();
    }
}
