package com.sid_upadhyayula.azure_springboot.model;

public class OpsEventXml {
    private String id;
    private String timestamp;
    private String service;
    private String severity;
    private String message;

    public OpsEventXml() {}

    public OpsEventXml(String id, String timestamp, String service, String severity, String message) {
        this.id = id;
        this.timestamp = timestamp;
        this.service = service;
        this.severity = severity;
        this.message = message;
    }

    public String getId() { return id; }
    public String getTimestamp() { return timestamp; }
    public String getService() { return service; }
    public String getSeverity() { return severity; }
    public String getMessage() { return message; }

    public void setId(String id) { this.id = id; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public void setService(String service) { this.service = service; }
    public void setSeverity(String severity) { this.severity = severity; }
    public void setMessage(String message) { this.message = message; }
}