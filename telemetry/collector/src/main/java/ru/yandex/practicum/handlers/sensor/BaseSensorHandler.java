package ru.yandex.practicum.handlers.sensor;

import lombok.RequiredArgsConstructor;
import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.beans.factory.annotation.Value;
import ru.yandex.practicum.enums.SensorEventType;
import ru.yandex.practicum.kafka.KafkaProducer;
import ru.yandex.practicum.models.SensorEvent;

@RequiredArgsConstructor
public abstract class BaseSensorHandler implements SensorEventHandler {

    private final KafkaProducer producer;

    @Value("${topic.telemetry-sensors}")
    private String topic;

    @Override
    public void handleEvent(SensorEvent sensorEvent) {
        producer.send(toAvro(sensorEvent), sensorEvent.getHubId(), sensorEvent.getTimestamp(), topic);
    }

    @Override
    public abstract SensorEventType getType();

    public abstract SpecificRecordBase toAvro(SensorEvent sensorEvent);
    }
