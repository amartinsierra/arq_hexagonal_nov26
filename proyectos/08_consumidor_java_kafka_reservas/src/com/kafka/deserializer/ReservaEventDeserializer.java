package com.kafka.deserializer;

import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafka.model.ReservaEvent;

public class ReservaEventDeserializer implements Deserializer<ReservaEvent> {

	private final ObjectMapper mapper = new ObjectMapper();

	@Override
	public ReservaEvent deserialize(String topic, byte[] data) {

		if (data == null) {
			return null;
		}

		try {
			return mapper.readValue(data, ReservaEvent.class);
		} catch (Exception e) {
			throw new SerializationException(
					"Error deserializando ReservaEvent", e);
		}
	}
}
