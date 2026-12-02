package com.homesync.backend.dto;

public record DeviceRequest(
  String deviceCode,
  String name,
  String type,
  Long roomId
) {}
