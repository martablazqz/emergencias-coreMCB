package com.emergencias.model;

public class EmergencyEvent {
    private String tipo;
    private String ubicacion;
    private String nombreUsuario;
    private String telefono;
    private int gravedad;  // nuevo atributo

    // Constructor con gravedad
    public EmergencyEvent(String tipo, String ubicacion, String nombreUsuario, String telefono, int gravedad) {
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.nombreUsuario = nombreUsuario;
        this.telefono = telefono;
        this.gravedad = gravedad;
    }

    // Getters
    public String getTipo() { return tipo; }
    public String getUbicacion() { return ubicacion; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getTelefono() { return telefono; }
    public int getGravedad() { return gravedad; }

    @Override
    public String toString() {
        return "Emergencia: " + tipo + ", Ubicación: " + ubicacion +
               ", Usuario: " + nombreUsuario + ", Teléfono: " + telefono +
               ", Gravedad: " + gravedad;
    }
}
