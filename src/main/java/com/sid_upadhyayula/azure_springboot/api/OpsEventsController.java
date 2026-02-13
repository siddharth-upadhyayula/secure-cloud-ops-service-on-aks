package com.sid_upadhyayula.azure_springboot.api;

import com.sid_upadhyayula.azure_springboot.model.*;
import com.sid_upadhyayula.azure_springboot.store.*;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import com.sid_upadhyayula.azure_springboot.model.*;
import java.util.stream.Collectors;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OpsEventsController {

    private final OpsEventStore store;

    public OpsEventsController(OpsEventStore store) {
        this.store = store;
    }

    // Public endpoint (good for quick checks without auth)
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    // Protected endpoints: JSON + XML content negotiation based on Accept header
    @GetMapping(value = "/events", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public List<OpsEvent> listEvents() {
        return store.all();
    }
    
    @GetMapping(value = "/events.xml", produces = MediaType.APPLICATION_XML_VALUE)
    public OpsEventsXmlResponse listEventsXml() {
        var xmlEvents = store.all().stream()
                .map(e -> new OpsEventXml(
                        e.getId(),
                        e.getTimestamp() == null ? null : e.getTimestamp().toString(),
                        e.getService(),
                        e.getSeverity(),
                        e.getMessage()
                ))
                .collect(Collectors.toList());

        return new OpsEventsXmlResponse(xmlEvents);
    }

    @PostMapping(value = "/events",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public OpsEvent createEvent(@Valid @RequestBody OpsEventCreateRequest req) {
        OpsEvent event = new OpsEvent(req.getService(), req.getSeverity(), req.getMessage());
        return store.add(event);
    }
}
