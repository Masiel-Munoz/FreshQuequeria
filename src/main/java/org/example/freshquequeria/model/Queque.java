package org.example.freshquequeria.model;

public class Queque extends Producto {
    private static final long PRECIO_BASE_UNIDAD = 7000L;
    private static final long RECARGO_MOSTACILLA = 500L;
    private static final long RECARGO_CHIPS = 1000L;
    private static final long RECARGO_NUECES = 1500L;

    private String complementoQueque;
    //cuarentena
    private String saborQueque;

    public Queque(int id, Cliente cliente, int unidades, boolean delivery, String ubicacion, String fecha, String hora, String estado,
                  String complementoQueque, String SaborQueque) {
        super(id, cliente, unidades, delivery, ubicacion, fecha, hora, estado);
        setComplementoQueque(complementoQueque);
        setSaborQueque(SaborQueque);
    }



    public String getComplementoQueque() {
        return complementoQueque;
    }

    public String getSaborQueque(){
        return saborQueque;
    }

    public void setComplementoQueque(String complementoQueque) {
        if (complementoQueque == null || complementoQueque.isBlank()) {
            this.complementoQueque = "Ninguno";//Valor por defecto.
        } else {
            this.complementoQueque = complementoQueque;
        }
    }

    private void setSaborQueque(String saborQueque) {
        if (saborQueque == null || saborQueque.isBlank()) {
            this.saborQueque = "Vainilla";//Valor por defecto.
        } else {
            this.saborQueque = saborQueque;
        }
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

    @Override
    public int getUnidadesMinimas() {
        return 1;
    }

    @Override
    public int getUnidadesMaximas() {
        return 4;
    }
}