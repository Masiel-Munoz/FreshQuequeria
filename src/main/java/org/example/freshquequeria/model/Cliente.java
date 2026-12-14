package org.example.freshquequeria.model;

public class Cliente {
    private String rut, nombreCompleto, telefono;

    public Cliente(String rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío.");
        }

        String rutLimpio = rut.trim().replace(".", "").replace("-", "").toUpperCase();

        if (rutLimpio.length() < 8 || rutLimpio.length() > 9) {//Verifica el largo del rut.
            throw new IllegalArgumentException("RUT inválido, no debe tener puntos ni guion (ej: 12345678K).");
        }

        String cuerpo = rutLimpio.substring(0, rutLimpio.length() - 1);//Toma el texto desde la posición 0 hasta el penúltimo carácter.
        char dv = rutLimpio.charAt(rutLimpio.length() - 1);//Toma el último carácter del texto (dígito verificador).

        if (!cuerpo.matches("\\d+")) {//Comprueba si un caracter NO coincida con un dígito numérico (\\d), dando igual si estos se repiten (+).
            throw new IllegalArgumentException("RUT inválido, no debe tener puntos ni guion (ej: 12345678K).");
        }

        if (!Character.isDigit(dv) && dv != 'K') {//Comprueba que el dígito verificador sea un número o la letra K.
            throw new IllegalArgumentException("El dígito verificador debe ser un número o la letra K.");
        }

        String cuerpoFormateado;

        if (cuerpo.length() == 8) {
            cuerpoFormateado = cuerpo.substring(0, 2) + "." + cuerpo.substring(2, 5) + "." + cuerpo.substring(5, 8);
        } else {
            cuerpoFormateado = cuerpo.substring(0, 1) + "." + cuerpo.substring(1, 4) + "." + cuerpo.substring(4, 7);
        }

        this.rut = cuerpoFormateado + "-" + dv;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {//Comprueba que el nombre no esté vacío.
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        String nombreLimpio = nombreCompleto.trim();

        if (nombreLimpio.length() < 3 || nombreLimpio.length() > 50) {//Comprueba el largo del nombre.
            throw new IllegalArgumentException("El nombre debe tener entre 3 a 50 caracteres.");
        }

        if (!nombreLimpio.matches("^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\\s]+$")) {//Comprueba que el texto no tenga simbolos raros.
            throw new IllegalArgumentException("El nombre solo puede contener letras.");
        }

        if (nombreLimpio.contains("  ")) {//Comprueba que no haya más de un espacio entre palabras.
            throw new IllegalArgumentException("El nombre no puede tener más de un espacio entre palabras.");
        }

        String[] palabras = nombreLimpio.split(" ");
        StringBuilder nombreFormateado = new StringBuilder();

        for (String palabra : palabras) {
            String primeraLetra = palabra.substring(0, 1).toUpperCase();
            String restoPalabra = palabra.substring(1).toLowerCase();
            nombreFormateado.append(primeraLetra).append(restoPalabra).append(" ");
        }

        this.nombreCompleto = nombreFormateado.toString().trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }

        String telefonoLimpio = telefono.trim();

        if (!telefonoLimpio.matches("^9\\d{8}$")) {//Obliga que el primer caracter sea 9 (^9), que no haya nada distinto a un número (\\d), que hayan exactamente 8 números ({8} aparte del 9) y eso sea el final ($).
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos y comenzar con 9 (ej: 912345678).");
        }

        this.telefono = telefonoLimpio;
    }

    @Override
    public String toString() {
        return this.rut; // Displays e.g. "12.123.456-7"
    }
}