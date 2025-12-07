package com.st_rtp.st_rtp.DTO;

public class IncidentEvent {

    private String line;
    private String type;

    public IncidentEvent() {}

    public IncidentEvent(String line, String type) {
        this.line = line;
        this.type = type;
    }

    public String getLine() { return line; }
    public void setLine(String line) { this.line = line; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}