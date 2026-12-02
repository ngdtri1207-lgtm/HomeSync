package com.homesync.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "devices")
public class Device {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "device_code", nullable = false, unique = true)
  private String deviceCode;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String type; // ACTUATOR hoặc SENSOR

  @Column(nullable = false)
  private String status = "OFF";

  @Column(nullable = false)
  private boolean online = false;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "room_id")
  private Room room;

  @Column(name = "update_at")
  private LocalDateTime updatedAt;

  @PrePersist
  @PreUpdate
  public void touchUpdateAt() {
    this.updatedAt = LocalDateTime.now();
  }

  public Device() {}
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getDeviceCode() { return deviceCode; }
  public void setDeviceCode(String deviceCode) { this.deviceCode = deviceCode; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getType() { return type; }
  public void setType(String type) { this.type = type; }
  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
  public boolean isOnline() { return online; }
  public void setOnline(boolean online) { this.online = online; }
  public Room getRoom() { return room; }
  public void setRoom(Room room) { this.room = room; }
  public LocalDateTime getUpdatedAt() { return updatedAt; }
  public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
