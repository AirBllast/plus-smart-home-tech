package ru.yandex.practicum.handlers.sensor;

import ru.yandex.practicum.enums.SensorEventType;
import ru.yandex.practicum.models.SensorEvent;

public interface SensorEventHandler {


    void handleEvent(SensorEvent sensorEvent);

    SensorEventType getType();
}
