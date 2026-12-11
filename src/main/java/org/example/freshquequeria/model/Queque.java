package org.example.freshquequeria.model;

public class Queque extends Producto {
    private static final long PRECIO_BASE_UNIDAD = 7000L;
    private static final long RECARGO_MOSTACILLA = 500L;
    private static final long RECARGO_CHIPS = 1000L;
    private static final long RECARGO_NUECES = 1500L;

    private String saborQueque, complementoQueque;

    public Queque(int id, Cliente cliente, int unidades, boolean delivery, String ubicacion, String fecha, String hora, String estado,
                  String saborQueque, String complementoQueque) {
        super(id, cliente, unidades, delivery, ubicacion, fecha, hora, estado);
        setSaborQueque(saborQueque);
        setComplementoQueque(complementoQueque);
    }

    public String getSaborQueque() {
        return saborQueque;
    }

    public void setSaborQueque(String saborQueque) {
        if (saborQueque == null || saborQueque.isBlank()) {
            throw new IllegalArgumentException("Escoja un sabor para el queque.");
        }
        this.saborQueque = saborQueque;
    }

    public String getComplementoQueque() {
        return complementoQueque;
    }

    public void setComplementoQueque(String complementoQueque) {
        if (complementoQueque == null || complementoQueque.isBlank()) {
            throw new IllegalArgumentException("Escoja un complemento para el queque.");
        }
        this.complementoQueque = complementoQueque;
    }

    @Override
    public int limiteUnidades() {
        return 4;
    }

    @Override
    public String getTipo() {
        return "Queque";
    }

    @Override
    public String getPrefijoCod() {
        return "QQ";
    }


    @Override
    public long getValor() {
        long recargo = switch (complementoQueque) {//Se le asigna el complemento seleccionado a la variable recargo.
            case "Mostacilla" -> RECARGO_MOSTACILLA;//Si el texto es "Mostacilla" devuelve 500 y se cierra el switch.
            case "Chips de chocolate" -> RECARGO_CHIPS;//Si el texto es "Chips de chocolate" devuelve 1000 y se cierra el switch.
            case "Nueces" -> RECARGO_NUECES;//Si el texto es "Nueces" devuelve 1500 y se cierra el switch.
            default -> 0L;//Si no es ninguna de las anteriores, devuelve 0 y cierra el switch.
        };
        return (PRECIO_BASE_UNIDAD + recargo) * getUnidades();//Se suma el precio base más el recargo elegido y se multiplica por getUnidades().
    }
}