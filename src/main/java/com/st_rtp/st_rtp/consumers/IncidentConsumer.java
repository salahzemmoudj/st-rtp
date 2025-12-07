package com.st_rtp.st_rtp.consumers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.st_rtp.st_rtp.DTO.IncidentEvent;
import com.st_rtp.st_rtp.services.LineStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class IncidentConsumer {

    @Autowired
    private LineStatusService service;

    private final ObjectMapper mapper = new ObjectMapper();

    @KafkaListener(topics = "traffic.incidents", groupId = "ratp-group")
    public void consume(String message) throws Exception {

        IncidentEvent event = mapper.readValue(message, IncidentEvent.class);

        System.out.println("⚠ Incident reçu : " + event.getLine());

        service.updateIncident(event.getLine(), event.getType());
    }
}