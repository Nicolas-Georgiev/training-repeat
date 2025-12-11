package com.example.traningrepeat.entrenamientos;

public class Entrenamiento {
    private final String nombre;
    private final String tipo;

    public Entrenamiento(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }
}
