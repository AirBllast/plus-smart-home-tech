package ru.yandex.practicum.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import ru.yandex.practicum.enums.DeviceActionType;

@Getter
@Setter
public class DeviceAction {

    @NotBlank
    private  String sensorId;

    @NotNull
    private DeviceActionType type;

    private Integer value;
}
