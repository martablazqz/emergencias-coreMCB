package com.emergencias.alert;

import com.emergencias.model.EmergencyEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;

public class AlertSender {

    public void sendAlert(EmergencyEvent event) {
        if (event != null) {
            System.out.println("Enviando alerta a 112: en " + event.getUbicacion());
            // Guardar en archivo de alertas
            try (FileWriter writer = new FileWriter("src/main/resources/alertas.txt", true)) {
                writer.write(event.toString() + "\n");
            } catch (IOException e) {
                System.err.println("Error al escribir alerta: " + e.getMessage());
            }
        }
    }

    public void notifyContacts() {
        List<String> contactos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("src/main/resources/users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                contactos.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error al leer contactos: " + e.getMessage());
        }

        for (String c : contactos) {
            System.out.println("Notificando contacto: " + c);
        }
    }
}
