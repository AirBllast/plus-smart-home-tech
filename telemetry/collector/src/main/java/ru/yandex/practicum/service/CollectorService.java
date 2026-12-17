package ru.yandex.practicum.service;

import ru.yandex.practicum.models.HubEvent;
import ru.yandex.practicum.models.SensorEvent;

public interface CollectorService {

    void collectSensorEvent(SensorEvent sensor);

    void collectHubEvent(HubEvent hub);
}
