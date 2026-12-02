package com.homesync.backend.repository;

import com.homesync.backend.entity.SensorLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SensorLogRepository extends JpaRepository<SensorLog, Long>{
  List<SensorLog> findTop20ByDeviceDeviceCodeOrderByRecordedAtDesc(String deviceCode);
}
