package com.emergencias.main;

import com.emergencias.controller.EmergencyManager;

public class Main {

    public static void main(String[] args) {
        int umbral = 5; // Umbral de gravedad configurable
        EmergencyManager manager = new EmergencyManager(umbral);
        manager.startSystem();
    }
}
