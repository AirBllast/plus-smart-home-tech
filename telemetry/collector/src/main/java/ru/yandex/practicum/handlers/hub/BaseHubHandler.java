package ru.yandex.practicum.handlers.hub;

import lombok.RequiredArgsConstructor;
import org.apache.avro.specific.SpecificRecordBase;
import org.springframework.beans.factory.annotation.Value;
import ru.yandex.practicum.enums.HubEventType;
import ru.yandex.practicum.kafka.KafkaProducer;
import ru.yandex.practicum.models.HubEvent;

@RequiredArgsConstructor
public abstract class BaseHubHandler implements HubEventHandler {

    private final KafkaProducer producer;

    @Value("${topic.telemetry-hubs}")
    private String topic;

    @Override
    public void handleEvent(HubEvent hubEvent) {
        producer.send(toAvro(hubEvent), hubEvent.getHubId(), hubEvent.getTimestamp(), topic);
    }

    @Override
    public abstract HubEventType getType();

    public abstract SpecificRecordBase toAvro(HubEvent hubEvent);

}
