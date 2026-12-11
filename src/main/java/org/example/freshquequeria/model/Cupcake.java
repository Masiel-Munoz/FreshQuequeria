package org.example.freshquequeria.model;

public class Cupcake extends Producto{
    private boolean SaborBase, Decorado, Relleno; //sabor base es boolean debido a que son 2 opciones, si resulta mejor dejarlo como string, cambiarlo

    public Cupcake(boolean delivery, String fechaEntrega, String horaEntrega, boolean saborBase, boolean decorado, boolean relleno) {
        super(delivery, fechaEntrega, horaEntrega);
        SaborBase = saborBase;
        Decorado = decorado;
        Relleno = relleno;
    }

    public boolean isSaborBase() {
        return SaborBase;
    }

    public boolean isDecorado() {
        return Decorado;
    }

    public boolean isRelleno() {
        return Relleno;
    }

    @Override
    public int getUnidades() {
        return 0;
    }

    @Override
    public String getTipo() {
        return "Cupcake";
    }

    @Override
    public int limiteUnidades() {
        return 10;
    }

    @Override
    public String getPrefijoCod() {
        return "CK";
    }

    @Override
    public long getValor() {
        return 1500;
    }
}

/*
Cupcake: sabor base (Vainilla/Chocolate), decorado (sí/no), y relleno (sí/no).
 */
