package com.homesync.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity 
@Table(name = "sensor_logs")
public class SensorLog {
  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "device_id", nullable = false)
  private Device device;

  @Column(nullable = false)
  private String metric;

  @Column(nullable = false)
  private Double value;
  private String unit;

  @Column(name = "recorded_at", nullable = false)
  private LocalDateTime recordedAt = LocalDateTime.now();

  public SensorLog() {}

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Device getDevice() { return device; }
  public void setDevice(Device device) { this.device = device; }
  public String getMetric() { return metric; }
  public void setMetric(String metric) { this.metric = metric; }
  public Double getValue() { return value; }
  public void setValue(Double value) { this.value = value; }
  public String getUnit() { return unit; }
  public void setUnit(String unit) { this.unit = unit; }
  public LocalDateTime getRecordedAt() { return recordedAt; }
  public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }
}
