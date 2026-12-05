package org.example.freshquequeria.model;

public class Cliente {
    private String Rut,NombreCompleto;
    private int Telefono;

    public Cliente(String rut, String nombreCompleto, int telefono) {
        Rut = rut;
        NombreCompleto = nombreCompleto;
        Telefono = telefono;
    }

    public String getRut() {
        return Rut;
    }

    public String getNombreCompleto() {
        return NombreCompleto;
    }

    public int getTelefono() {
        return Telefono;
    }
}

/*
Entidad relacionada:
El cliente deberá de ingresar su RUT, nombre completo y teléfono para solicitar el producto de su interés.
 */