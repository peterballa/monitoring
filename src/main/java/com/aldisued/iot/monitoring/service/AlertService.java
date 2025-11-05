package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.mapper.AlertMapper;
import com.aldisued.iot.monitoring.repository.AlertRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import java.util.UUID;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AlertService {

  private final AlertRepository alertRepository;
  private final SensorRepository sensorRepository;
  private final KafkaTemplate<String, AlertDto> kafkaTemplate;
  private final AlertMapper alertMapper;

  public AlertService(
          AlertRepository alertRepository,
          SensorRepository sensorRepository,
          KafkaTemplate<String, AlertDto> kafkaTemplate,
          AlertMapper alertMapper
  ) {
    this.alertRepository = alertRepository;
    this.sensorRepository = sensorRepository;
    this.kafkaTemplate = kafkaTemplate;
    this.alertMapper = alertMapper;
  }

  public Alert saveAlert(AlertDto alertDto) {
      Sensor sensor = sensorRepository.findById(alertDto.sensorId())
              .orElseThrow(() -> new EntityNotFoundException(
                      "Sensor not found with id: " + alertDto.sensorId()));

      Alert alert = alertMapper.toEntity(alertDto, sensor);

      kafkaTemplate.send("alerts", alertDto);

      return alertRepository.save(alert);
  }

  public AlertDto findLastAlertBySensorId(UUID sensorId) {
      return alertRepository.findFirstBySensor_IdOrderByTimestampDesc(sensorId)
              .map(alertMapper::toDto)
              .orElse(null);
  }
}
