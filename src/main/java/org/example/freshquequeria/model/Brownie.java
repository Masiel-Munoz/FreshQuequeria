package org.example.freshquequeria.model;

public class Brownie extends Producto{
    private int Porcentaje_choco; //No estoy segura si deberia ser int o double, ahi veremos mejor en la implementacion xd
    private String Tipo_brownie; //probar implementacion con combobox

    public Brownie(boolean delivery, String fechaEntrega, String horaEntrega, int porcentaje_choco, String tipo_brownie) {
        super(delivery, fechaEntrega, horaEntrega);
        Porcentaje_choco = porcentaje_choco;
        Tipo_brownie = tipo_brownie;
    }

    public int getPorcentaje_choco() {
        return Porcentaje_choco;
    }

    public String getTipo_brownie() {
        return Tipo_brownie;
    }

    @Override //en la implementacion x2 xd
    public int getUnidades() {
        return 0;
    }

    @Override
    public String getTipo() {
        return "Brownie";
    }

    //añadidos debido a que el programa solicitaba el overide del metodo para iniciar xs

    @Override
    public int limiteUnidades() {
        return 4;
    }

    @Override
    public String getPrefijoCod() {
        return "BW";
    }

    @Override
    public long getValor() {
        return 5000;
    }
}

/*
Brownie: porcentaje chocolate (mínimo 50% máximo 85%) y tipo (Chewie, Fudgy, Cakey).
 */