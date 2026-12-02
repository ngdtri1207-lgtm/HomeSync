package com.homesync.backend.mqtt;

import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;

@Service
public class MqttPublisherService {
  private final MqttClient mqttClient;

  public MqttPublisherService(MqttClient mqttClient) {
    this.mqttClient = mqttClient;
  }

  public void sendCommand(String deviceCode, String status) {
    String topic = "homesync/devices/" + deviceCode + "/command";
    String payload = "{\"status\":\"" + status.toUpperCase() + "\"}";
    try{
      MqttMessage message = new MqttMessage(payload.getBytes(StandardCharsets.UTF_8));
      message.setQos(1);
      mqttClient.publish(topic, message);
      System.out.println("[MQTT PUB] " + topic + " -> " + payload);
    } catch (MqttException e) {
      throw new RuntimeException("Error sending MQTT command: " + e.getMessage(), e); 
    }
  }
}
