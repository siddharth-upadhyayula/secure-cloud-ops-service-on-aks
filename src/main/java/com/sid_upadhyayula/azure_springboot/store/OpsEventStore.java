package com.sid_upadhyayula.azure_springboot.store;

import com.sid_upadhyayula.azure_springboot.model.*;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Component;

@Component
public class OpsEventStore {
    private final CopyOnWriteArrayList<OpsEvent> events = new CopyOnWriteArrayList<>();

    public OpsEventStore() {
        events.add(new OpsEvent("ops-events", "INFO", "Service started"));
    }

    public List<OpsEvent> all() {
        return List.copyOf(events);
    }

    public OpsEvent add(OpsEvent e) {
        // Normalize: ensure id/timestamp exist for POSTed payloads
        if (e.getId() == null || e.getId().isBlank()) {
            OpsEvent generated = new OpsEvent(e.getService(), e.getSeverity(), e.getMessage());
            events.add(generated);
            return generated;
        }
        events.add(e);
        return e;
    }
}
