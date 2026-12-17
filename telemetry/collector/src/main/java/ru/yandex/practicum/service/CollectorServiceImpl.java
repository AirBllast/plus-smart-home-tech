package ru.yandex.practicum.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.enums.HubEventType;
import ru.yandex.practicum.enums.SensorEventType;
import ru.yandex.practicum.handlers.hub.HubEventHandler;
import ru.yandex.practicum.handlers.sensor.SensorEventHandler;
import ru.yandex.practicum.models.HubEvent;
import ru.yandex.practicum.models.SensorEvent;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
public class CollectorServiceImpl implements CollectorService {

    private final Map<SensorEventType, SensorEventHandler> sensorEventHandlers;
    private final Map<HubEventType, HubEventHandler> hubEventHandlers;

    public CollectorServiceImpl(
            List<SensorEventHandler> sensorHandlers,
            List<HubEventHandler> hubHandlers
    ) {
        this.sensorEventHandlers = sensorHandlers.stream()
                .collect(Collectors.toUnmodifiableMap(
                        SensorEventHandler::getType,
                        Function.identity()
                ));
        this.hubEventHandlers = hubHandlers.stream()
                .collect(Collectors.toUnmodifiableMap(
                        HubEventHandler::getType,
                        Function.identity()
                ));
    }

    @Override
    public void collectSensorEvent(SensorEvent sensorEvent) {
        SensorEventHandler handler = sensorEventHandlers.get(sensorEvent.getType());
        if (handler == null) {
            log.warn("Нет handler для SensorEventType: {}", sensorEvent.getType());
            return;
        }
        try {
            handler.handleEvent(sensorEvent);
        } catch (Exception e) {
            log.error("Ошибка при обработке sensorEvent: {}", sensorEvent, e);
        }
    }

    @Override
    public void collectHubEvent(HubEvent hubEvent) {
        HubEventHandler handler = hubEventHandlers.get(hubEvent.getType());
        if (handler == null) {
            log.warn("Нет handler для HubEventType: {}", hubEvent.getType());
            return;
        }
        try {
            handler.handleEvent(hubEvent);
        } catch (Exception e) {
            log.error("Ошибка при обработке hubEvent: {}", hubEvent, e);
        }
    }
}
