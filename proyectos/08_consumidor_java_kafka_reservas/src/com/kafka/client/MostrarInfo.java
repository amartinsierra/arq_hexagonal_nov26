package com.kafka.client;

import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import com.kafka.deserializer.ReservaEventDeserializer;
import com.kafka.model.ReservaEvent;

public class MostrarInfo {
	private static KafkaConsumer<String,ReservaEvent> consumer;
	static final String TOPIC_NAME="reservaTopic";
	static {
		Properties props = new Properties();
		props.put("group.id", "GroupA");
		props.put("bootstrap.servers", "localhost:9092");
		props.put("key.deserializer",
		        "org.apache.kafka.common.serialization.StringDeserializer");

		props.put("value.deserializer", ReservaEventDeserializer.class.getName());
		consumer=new KafkaConsumer<>(props);
	}

	public static void main(String[] args) {
		consumer.subscribe(List.of(TOPIC_NAME));
		while(true) {
			ConsumerRecords<String, ReservaEvent> records=consumer.poll(Duration.ofMillis(1000));
			records.forEach(r->System.out.println("Curso reservado: "+r.value().curso()+" Plazas disponibles: "+r.value().disponibles()));
		}

	}

}
