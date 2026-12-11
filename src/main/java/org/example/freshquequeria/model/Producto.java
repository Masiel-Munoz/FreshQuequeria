package org.example.freshquequeria.model;

import java.time.DayOfWeek;//Identificar los días de la semana.
import java.time.LocalDate;//Representa una fecha.
import java.time.LocalTime;//Representa una hora.
import java.time.format.DateTimeFormatter;//Definir y leer formatos de fecha y hora.
import java.time.format.DateTimeParseException;//Excepción por si el texto no cumple el formato.

public abstract class Producto implements CalcularCosto{
    private static final int DIAS_MINIMOS = 2;
    private static final int DIAS_MAXIMOS = 30;
    private static final LocalTime HORA_APERTURA = LocalTime.of(9, 0);
    private static final LocalTime HORA_CIERRE = LocalTime.of(19, 0);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private int id;
    private Cliente cliente;
    private int unidades;
    private boolean delivery;
    private String ubicacion;
    private String fecha;
    private String hora;
    private String estado;

    protected Producto(int id, Cliente cliente, int unidades, boolean delivery, String ubicacion, String fecha, String hora, String estado) {
        setId(id);
        setCliente(cliente);
        setUnidades(unidades);
        setDelivery(delivery);
        setUbicacion(ubicacion);
        setFecha(fecha);
        setHora(hora);
        setEstado(estado);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente()  {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Asocie un cliente al pedido");
        }
        this.cliente = cliente;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setUnidades(int unidades) {
        if (unidades < getUnidadesMinimas() || unidades > getUnidadesMaximas()) {
            throw new IllegalArgumentException("Solo se pueden pedir entre " + getUnidadesMinimas() + " y " + getUnidadesMaximas() + " unidades de " + getTipo() + " por cliente.");
        }
        this.unidades = unidades;
    }

    public boolean isDelivery() {
        return delivery;
    }

    public void setDelivery(boolean delivery) {
        this.delivery = delivery;
        if (!delivery) {
            this.ubicacion = null;
        }
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        if (this.delivery) {
            if (ubicacion == null || ubicacion.isBlank()) {
                throw new IllegalArgumentException("Ingrese una dirección para el delivery.");
            }

            if (ubicacion.trim().length() > 80) {
                throw new IllegalArgumentException("La ubicación no puede superar los 80 caracteres.");
            }

            this.ubicacion = ubicacion.trim();
        } else {
            this.ubicacion =  null;
        }
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fechaEntregaRetiro) {//10/10/2026
        if (fechaEntregaRetiro == null || fechaEntregaRetiro.isBlank()) {
            throw new IllegalArgumentException("La fecha de entrega no puede estar vacía.");
        }
        try {
            LocalDate fecha = LocalDate.parse(fechaEntregaRetiro, FORMATO_FECHA);//Convierte el texto recibido en un LocalDate usando el formato dd/mm/aaaa.
            LocalDate hoy = LocalDate.now();//Obtiene la fecha actual del sistema y la guarda en hoy.
            LocalDate fechaMinima = hoy.plusDays(DIAS_MINIMOS);//Calcula la suma de los días mínimos a la fecha actual.
            LocalDate fechaMaxima = hoy.plusDays(DIAS_MAXIMOS);//Calcula la suma de los días máximos a la fecha actual.

            if (fecha.isBefore(fechaMinima)) {//Validación de fecha mínima de pedido.
                throw new IllegalArgumentException("El pedido requiere al menos " + DIAS_MINIMOS + " días de anticipación (desde el " + fechaMinima.format(FORMATO_FECHA) + ").");
            }

            if (fecha.isAfter(fechaMaxima)) {//Validación de fecha máxima de pedido.
                throw new IllegalArgumentException("Solo se aceptan reservas con hasta " + DIAS_MAXIMOS + " días de anticipación (hasta el " + fechaMaxima.format(FORMATO_FECHA) + ").");
            }

            if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {//Valida si la fecha ingresada cae un domingo.
                throw new IllegalArgumentException("No se realizan entregas ni retiros los domingos.");
            }
            this.fecha = fechaEntregaRetiro;//Si pasó todas las validaciones anteriores, guarda la fecha en el atributo.

        } catch (DateTimeParseException e) {//Captura el error si se ingresó una fecha inexistente.
            throw new IllegalArgumentException("Formato de fecha inválido. Use el formato dd/mm/aaaa (ej: 20/12/2026)");
        }
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String horaEntrega) {
        if (horaEntrega == null || horaEntrega.isBlank()) {
            throw new IllegalArgumentException("La hora de entrega no puede estar vacía.");
        }
        try {
            LocalTime hora = LocalTime.parse(horaEntrega, FORMATO_HORA);//Convierte el texto recibido en un LocalTime usando el formato 24 horas hh:mm.

            if (hora.isBefore(HORA_APERTURA) || hora.isAfter(HORA_CIERRE)) {//Verifica si la hora está antes o después de los horarios establecidos.
                throw new IllegalArgumentException("La hora de entrega o retiro debe estar entre las " + HORA_APERTURA + " y las " + HORA_CIERRE + ".");
            }
            this.hora = horaEntrega;//Si el horario es válido, se guarda en el atributo.

        } catch (DateTimeParseException e) {//Captura el error si la hora es inválida.
            throw new IllegalArgumentException("Formato de hora inválido. Use el formato 24 horas hh:mm (ej: 14:30)");
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            this.estado = "En preparación";
        } else {
            this.estado = estado;
        }
    }

    public abstract String getTipo();//Obliga a las subclases a definir su nombre de tipo.

    public abstract String getPrefijoCod();//Obliga a las subclases a definir su prefijo.

    public String getCodigo() {//Une el prefijo de la subclase con el guion y el id.
        return getPrefijoCod() + "-" + id;
    }

    public abstract int getUnidadesMinimas();//Obliga a las subclases a definir el mínimo de unidades para pedir.

    public abstract int getUnidadesMaximas();//Obliga a las subclases a definir el máximo de unidades para pedir.
}