package com.homesync.backend.repository;

import com.homesync.backend.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DeviceRepository extends JpaRepository<Device, Long>{
  Optional<Device> findByDeviceCode(String deviceCode);
  List<Device> findByRoomId(Long roomId);
}
