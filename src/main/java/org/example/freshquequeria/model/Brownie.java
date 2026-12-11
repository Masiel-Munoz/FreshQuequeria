package org.example.freshquequeria.model;

public class Brownie extends Producto {
    private static final long PRECIO_BASE_UNIDAD = 9000L;
    private static final long RECARGO_CACAO = 1000L;

    private int porcentajeCacao; //ComboBox: 50, 60, 70, 80.
    private String texturaBrownie; //ComboBox: Chewie, Fudgy, Cakey.


    public Brownie(int id, Cliente cliente, int unidades, boolean delivery, String ubicacion, String fecha, String hora, String estado,
                   int porcentajeCacao, String texturaBrownie) {
        super(id, cliente, unidades, delivery, ubicacion, fecha, hora, estado);
        setPorcentajeCacao(porcentajeCacao);
        setTexturaBrownie(texturaBrownie);
    }

    public int getPorcentajeCacao() {
        return porcentajeCacao;
    }

    public void setPorcentajeCacao(int porcentajeCacao) {
        if (porcentajeCacao <= 0) {
            this.porcentajeCacao = 50;//Valor por defecto.
        } else {
            this.porcentajeCacao = porcentajeCacao;
        }
    }

    public String getTexturaBrownie() {
        return texturaBrownie;
    }

    public void setTexturaBrownie(String texturaBrownie) {
        if (texturaBrownie == null || texturaBrownie.isBlank()) {
            this.texturaBrownie = "Fudgy";//Valor por defecto.
        } else {
            this.texturaBrownie = texturaBrownie;
        }
    }

    @Override
    public String getTipo() {
        return "Brownie";
    }

    @Override
    public String getPrefijoCod() {
        return "BW";
    }

    @Override
    public int getUnidadesMinimas() {
        return 1;
    }

    @Override
    public int getUnidadesMaximas() {
        return 4;
    }

    @Override
    public long getValor() {
        long extraCacao = ((porcentajeCacao - 50) / 10L) * RECARGO_CACAO;
        return (PRECIO_BASE_UNIDAD + extraCacao) * getUnidades();
    }
}