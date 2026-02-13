package com.sid_upadhyayula.azure_springboot.model;

import jakarta.validation.constraints.NotBlank;

public class OpsEventCreateRequest {
    @NotBlank
    private String service;

    @NotBlank
    private String severity;

    @NotBlank
    private String message;

    public String getService() { return service; }
    public String getSeverity() { return severity; }
    public String getMessage() { return message; }

    public void setService(String service) { this.service = service; }
    public void setSeverity(String severity) { this.severity = severity; }
    public void setMessage(String message) { this.message = message; }
}
