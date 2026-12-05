package org.example.freshquequeria.model;

public abstract class Producto {
    private boolean delivery;
    private String fechaEntrega;
    private String horaEntrega;

    protected Producto(boolean delivery, String fechaEntrega, String horaEntrega) {
        setDelivery(delivery);
        setFechaEntrega(fechaEntrega);
        setHoraEntrega(horaEntrega);
    }

    public boolean isDelivery() {
        return delivery;
    }

    public void setDelivery(boolean delivery) {
        this.delivery = delivery;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(String horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    //MÉT. ABSTRACTOS:
    public abstract int getUnidades();

    public abstract String getTipo();
}