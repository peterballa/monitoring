package com.aldisued.iot.monitoring.mapper;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorReading;
import org.springframework.stereotype.Component;

@Component
public class SensorReadingMapper {

    public SensorReading toEntity(SensorReadingDto dto, Sensor sensor) {
        return new SensorReading(
                dto.value(),
                dto.timestamp(),
                sensor
        );
    }

    //Remark: By mapstruct is cleaner
    //@Mapping(target = "id", ignore = true)
    //@Mapping(target = "sensor", source = "sensor")
    //SensorReading toEntity(SensorReadingDto dto, Sensor sensor);
}
