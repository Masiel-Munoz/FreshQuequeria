package org.example.freshquequeria.model;

public class Queque extends Producto{
    private String SaborPrincipal, ComplementoInterno;

    public Queque(boolean delivery, String fechaEntrega, String horaEntrega, String saborPrincipal, String complementoInterno) {
        super(delivery, fechaEntrega, horaEntrega);
        SaborPrincipal = saborPrincipal;
        ComplementoInterno = complementoInterno;
    }

    public String getSaborPrincipal() {
        return SaborPrincipal;
    }

    public String getComplementoInterno() {
        return ComplementoInterno;
    }

    @Override
    public int getUnidades() {
        return 0;
    }

    @Override
    public String getTipo() {
        return "QueQue";
    }
}

/*
Queque: sabor principal, complemento interno (nueces, chips, mostacilla).
 */