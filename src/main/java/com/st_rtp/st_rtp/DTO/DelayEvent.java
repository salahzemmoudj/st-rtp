package com.st_rtp.st_rtp.DTO;

public class DelayEvent {

    private String line;
    private String type;
    private int delay;

    public DelayEvent() {}

    public DelayEvent(String line, String type, int delay) {
        this.line = line;
        this.type = type;
        this.delay = delay;
    }

    public String getLine() { return line; }
    public void setLine(String line) { this.line = line; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getDelay() { return delay; }
    public void setDelay(int delay) { this.delay = delay; }
}
