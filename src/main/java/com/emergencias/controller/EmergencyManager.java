package com.emergencias.controller;

import com.emergencias.detector.EmergencyDetector;
import com.emergencias.alert.AlertSender;
import com.emergencias.model.EmergencyEvent;

public class EmergencyManager {

    private EmergencyDetector detector;
    private AlertSender sender;

    public EmergencyManager(int umbralGravedad) {
        detector = new EmergencyDetector(umbralGravedad);
        sender = new AlertSender();
    }

    public void startSystem() {
        try {
            EmergencyEvent event = detector.detectEvent();
            sender.sendAlert(event);
        } catch (Exception e) {
            System.err.println("Error en el sistema: " + e.getMessage());
        }
    }
}
