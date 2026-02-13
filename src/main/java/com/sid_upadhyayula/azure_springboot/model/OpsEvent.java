package com.sid_upadhyayula.azure_springboot.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public class OpsEvent {
    private String id;

    @NotNull
    private Instant timestamp;

    @NotBlank
    private String service;

    @NotBlank
    private String severity; // INFO/WARN/ERROR

    @NotBlank
    private String message;

    public OpsEvent() {}

    public OpsEvent(String service, String severity, String message) {
        this.id = UUID.randomUUID().toString();
        this.timestamp = Instant.now();
        this.service = service;
        this.severity = severity;
        this.message = message;
    }

    public String getId() { return id; }
    public Instant getTimestamp() { return timestamp; }
    public String getService() { return service; }
    public String getSeverity() { return severity; }
    public String getMessage() { return message; }

    public void setId(String id) { this.id = id; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    public void setService(String service) { this.service = service; }
    public void setSeverity(String severity) { this.severity = severity; }
    public void setMessage(String message) { this.message = message; }
}
