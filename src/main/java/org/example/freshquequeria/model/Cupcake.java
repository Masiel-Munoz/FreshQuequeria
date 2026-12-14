package org.example.freshquequeria.model;

public class Cupcake extends Producto {
    private static final long PRECIO_BASE_UNIDAD = 500L;
    private static final long RECARGO_SABOR_CACAO = 200L;
    private static final long RECARGO_RELLENO = 200L;
    private static final long RECARGO_DECORADO_CREMA = 100L;

    private String saborCupcake, rellenoCupcake;
    private boolean decoradoCremaCupcake;

    public Cupcake(int id, Cliente cliente, int unidades, boolean delivery, String ubicacion, String fecha, String hora, String estado,
                   String saborCupcake, String rellenoCupcake, boolean decoradoCremaCupcake) {
        super(id, cliente, unidades, delivery, ubicacion, fecha, hora, estado);
        setSaborCupcake(saborCupcake);
        setRellenoCupcake(rellenoCupcake);
        setDecoradoCremaCupcake(decoradoCremaCupcake);
    }

    public String getSaborCupcake() {
        return saborCupcake;
    }

    public void setSaborCupcake(String saborCupcake) {
        if (saborCupcake == null || saborCupcake.isBlank()) {
            this.saborCupcake = "Vainilla";//Valor por defecto
        } else {
            this.saborCupcake = saborCupcake;
        }
    }

    public String getRellenoCupcake() {
        return rellenoCupcake;
    }

    public void setRellenoCupcake(String rellenoCupcake) {
        if (rellenoCupcake == null || rellenoCupcake.isBlank()) {
            this.rellenoCupcake = "Ninguno";//Valor por defecto.
        } else {
            this.rellenoCupcake = rellenoCupcake;
        }
    }

    public boolean isDecoradoCremaCupcake() {
        return decoradoCremaCupcake;
    }

    public void setDecoradoCremaCupcake(boolean decoradoCremaCupcake) {
        this.decoradoCremaCupcake = decoradoCremaCupcake;
    }

    @Override
    public String getTipo() {
        return "Cupcake";
    }

    @Override
    public String getPrefijoCod() {
        return "CK";
    }

    @Override
    public int getUnidadesMinimas() {
        return 6;
    }

    @Override
    public int getUnidadesMaximas() {
        return 48;
    }

    @Override
    public long getValor() {
        long precioUnitario = PRECIO_BASE_UNIDAD;
        if ("Chocolate".equals(saborCupcake)) {
            precioUnitario += RECARGO_SABOR_CACAO;
        }

        if (!"Ninguno".equals(rellenoCupcake)) {
            precioUnitario += RECARGO_RELLENO;
        }

        if (decoradoCremaCupcake) {
            precioUnitario += RECARGO_DECORADO_CREMA;
        }
        return precioUnitario * getUnidades();
    }


}