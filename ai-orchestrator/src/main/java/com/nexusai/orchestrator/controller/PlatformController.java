package com.nexusai.orchestrator.controller;

import com.nexusai.orchestrator.dto.HealthResponse;
import com.nexusai.orchestrator.dto.PlatformInfoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class PlatformController {

    private final String applicationName;
    private final String version;

    public PlatformController(@Value("${spring.application.name}") String applicationName,
                              @Value("${nexusai.version}") String version) {
        this.applicationName = applicationName;
        this.version = version;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse(applicationName, "UP", version);
    }

    @GetMapping("/info")
    public PlatformInfoResponse info() {
        return new PlatformInfoResponse(
                "NexusAI", version, "AI Knowledge and Agent Orchestration Platform", "FOUNDATION");
    }
}
