package com.st_rtp.st_rtp.consumers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.st_rtp.st_rtp.DTO.DelayEvent;
import com.st_rtp.st_rtp.services.LineStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class DelayConsumer {

    @Autowired
    private LineStatusService service;

    private final ObjectMapper mapper = new ObjectMapper();

    @KafkaListener(topics = "traffic.delays", groupId = "ratp-group")
    public void consume(String message) throws Exception {

        DelayEvent event = mapper.readValue(message, DelayEvent.class);

        System.out.println("⏱ Retard reçu : " + event.getLine() + " -> " + event.getDelay() + " min");

        service.updateDelay(event.getLine(), event.getType(), event.getDelay());
    }
}