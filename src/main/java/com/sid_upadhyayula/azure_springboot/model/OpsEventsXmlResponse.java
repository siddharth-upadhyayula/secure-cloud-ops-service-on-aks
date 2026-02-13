package com.sid_upadhyayula.azure_springboot.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "events")
public class OpsEventsXmlResponse {

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "event")
    private List<OpsEventXml> events;

    public OpsEventsXmlResponse() {}

    public OpsEventsXmlResponse(List<OpsEventXml> events) {
        this.events = events;
    }

    public List<OpsEventXml> getEvents() { return events; }
    public void setEvents(List<OpsEventXml> events) { this.events = events; }
}