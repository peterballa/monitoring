package com.aldisued.iot.monitoring.mapper;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import org.springframework.stereotype.Component;

@Component
public class AlertMapper {
    public AlertDto toDto(Alert alert) {
        return new AlertDto(
                alert.getSensor().getId(),
                alert.getMessage(),
                alert.getTimestamp()
        );
    }

    public Alert toEntity(AlertDto alertDto, Sensor sensor) {
        return new Alert(
                alertDto.message(),
                alertDto.timestamp(),
                sensor
        );
    }
}
