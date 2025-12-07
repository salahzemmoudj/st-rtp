package com.st_rtp.st_rtp.producers;


import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;

import java.util.Properties;

public class RatpProducerSim {

    public static void main(String[] args) throws Exception {

        Properties props = new Properties();
        props.put("bootstrap.servers", "localhost:9092");
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");

        Producer<String, String> producer = new KafkaProducer<>(props);

        // Incident ligne 1
        producer.send(new ProducerRecord<>(
                "traffic.incidents",
                "13",
                "{ \"line\": \"13\", \"type\": \"metro\" }"
        ));

        // Retard bus 63
        producer.send(new ProducerRecord<>(
                "traffic.delays",
                "A",
                "{ \"line\": \"A\", \"type\": \"rer\", \"delay\": 12 }"
        ));

        System.out.println("Simulation envoyée !");
        producer.close();
    }
}
