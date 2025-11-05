package com.aldisued.iot.monitoring.exception;

public class SensorAlreadyExistsException extends RuntimeException{
    private final String sensorName;

    public SensorAlreadyExistsException(String sensorName) {
        super("Sensor with name '" + sensorName + "' already exists");
        this.sensorName = sensorName;
    }

    public String getSensorName() {
        return sensorName;
    }
}
