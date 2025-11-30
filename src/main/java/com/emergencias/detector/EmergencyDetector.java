package com.emergencias.detector;

import com.emergencias.model.EmergencyEvent;
import java.util.Scanner;

public class EmergencyDetector {

    private int umbralGravedad;

    public EmergencyDetector(int umbralGravedad) {
        this.umbralGravedad = umbralGravedad;
    }

    public EmergencyEvent detectEvent() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Sistema de Emergencias Iniciado ===");
        System.out.print("¿Desea activar una emergencia? (S/N): ");
        String respuesta = scanner.nextLine();

        if (!respuesta.equalsIgnoreCase("S")) {
            System.out.println("No se activó ninguna emergencia.");
            return null;
        }

        System.out.print("Introduce tipo de emergencia: ");
        String tipo = scanner.nextLine();

        System.out.print("Introduce ubicación simulada: ");
        String ubicacion = scanner.nextLine();

        System.out.print("Introduce nombre del usuario: ");
        String nombre = scanner.nextLine();

        System.out.print("Introduce teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Introduce gravedad (1-10): ");
        int gravedad = 0;
        try {
            gravedad = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Gravedad inválida, se asigna 1 por defecto.");
            gravedad = 1;
        }

        if (!validateSeverity(gravedad)) {
            System.out.println("Emergencia descartada por baja gravedad.");
            return null;
        }

        return new EmergencyEvent(tipo, ubicacion, nombre, telefono, gravedad);
    }

    private boolean validateSeverity(int gravedad) {
        System.out.println("Validando gravedad... (" + gravedad + ")");
        return gravedad >= umbralGravedad;
    }
}
