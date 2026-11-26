package com.nexusai.orchestrator.dto;

public record HealthResponse(String application, String status, String version) {}
