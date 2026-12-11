package org.example.freshquequeria.model;

public class Cliente {
    private String rut, nombreCompleto;
    private int Telefono;

    public Cliente(String rut, String nombreCompleto, int telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getTelefono() {
        return Telefono;
    }

    public void setTelefono(int telefono) {
        Telefono = telefono;
    }
}

/*
Entidad relacionada:
El cliente deberá de ingresar su RUT, nombre completo y teléfono para solicitar el producto de su interés.
 */