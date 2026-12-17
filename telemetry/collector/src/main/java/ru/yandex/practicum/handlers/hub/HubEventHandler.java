package ru.yandex.practicum.handlers.hub;

import ru.yandex.practicum.enums.HubEventType;
import ru.yandex.practicum.models.HubEvent;

public interface HubEventHandler {

    HubEventType getType();

    void handleEvent(HubEvent hubEvent);
}
