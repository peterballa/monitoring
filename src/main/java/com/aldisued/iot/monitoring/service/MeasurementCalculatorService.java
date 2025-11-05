package com.aldisued.iot.monitoring.service;


import java.util.List;
import java.util.OptionalDouble;

import org.springframework.stereotype.Service;

@Service
public class MeasurementCalculatorService {

  public List<Double> filterByAverageDeviation(List<Double> values, Double deviation) {
      if (deviation == null || deviation < 0.0 || deviation > 1.0) {
          throw new IllegalArgumentException("Deviation must be between 0.0 and 1.0 inclusive");
      }

      if (values == null || values.isEmpty()) {
          return List.of();
      }

      OptionalDouble averageOpt = values.stream()
              .mapToDouble(Double::doubleValue)
              .average();

      if (averageOpt.isEmpty()) {
          return List.of();
      }

      double average = averageOpt.getAsDouble();
      double acceptableRangeMin = average - average * deviation;
      double acceptableRangeMax = average + average * deviation;

      return values.stream()
              .filter(value -> value >= acceptableRangeMin && value <= acceptableRangeMax)
              .toList();
  }

  public List<Double> getMovingAverage(List<Double> data, int windowSize) {
    // TODO: Task 10
    return List.of();
  }

}
