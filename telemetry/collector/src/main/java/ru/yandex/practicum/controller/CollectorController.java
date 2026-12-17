package ru.yandex.practicum.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.models.HubEvent;
import ru.yandex.practicum.models.SensorEvent;
import ru.yandex.practicum.service.CollectorService;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/events")
public class CollectorController {

    private final CollectorService collectorService;

    @PostMapping("/sensors")
    public void collectSensorEvent(@Valid @RequestBody SensorEvent sensor) {
        log.info("POST /events/sensors — Получено событие sensorEvent: {}", sensor);
        collectorService.collectSensorEvent(sensor);


    }

    @PostMapping("/hubs")
    public void collectHubEvent(@Valid @RequestBody HubEvent hub) {
        log.info("POST /events/hubs — Получено событие hubEvent: {}", hub);
        collectorService.collectHubEvent(hub);
    }

}
