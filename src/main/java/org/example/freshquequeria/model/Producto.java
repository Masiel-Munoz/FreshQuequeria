package org.example.freshquequeria.model;

import java.time.DayOfWeek;//Identificar los días de la semana.
import java.time.LocalDate;//Representa una fecha.
import java.time.LocalTime;//Representa una hora.
import java.time.format.DateTimeFormatter;//Definir y leer formatos de fecha y hora.
import java.time.format.DateTimeParseException;//Excepción por si el texto no cumple el formato.

public abstract class Producto {
    private static final int DIAS_MINIMOS = 2;
    private static final int DIAS_MAXIMOS = 30;
    private static final LocalTime HORA_APERTURUA = LocalTime.of(9, 0);
    private static final LocalTime HORA_CIERRE = LocalTime.of(19, 0);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private boolean delivery;
    private String fechaEntregaRetiro;
    private String horaEntrega;

    protected Producto(boolean delivery, String fechaEntrega, String horaEntrega) {
        setDelivery(delivery);
        setFechaEntregaRetiro(fechaEntrega);
        setHoraEntrega(horaEntrega);
    }

    public boolean isDelivery() {
        return delivery;
    }

    public void setDelivery(boolean delivery) {
        this.delivery = delivery;
    }

    public String getFechaEntregaRetiro() {
        return fechaEntregaRetiro;
    }

    public void setFechaEntregaRetiro(String fechaEntregaRetiro) {//10/10/2026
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
                throw new IllegalArgumentException("Solo se aceptan reservas con hasta " + DIAS_MINIMOS + " días de anticipación (hasta el " + fechaMaxima.format(FORMATO_FECHA) + ").");
            }

            if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {//Valida si la fecha ingresada cae un domingo.
                throw new IllegalArgumentException("No se realizan entregas ni retiros los domingos.");
            }
            this.fechaEntregaRetiro = fechaEntregaRetiro;//Si pasó todas las validaciones anteriores, guarda la fecha en el atributo.

        } catch (DateTimeParseException e) {//Captura el error si se ingresó una fecha inexistente.
            throw new IllegalArgumentException("Formato de fecha inválido. Use el formato dd/mm/aaaa (ej: 20/12/2026)");
        }
    }

    public String getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(String horaEntrega) {
        if (horaEntrega == null || horaEntrega.isBlank()) {
            throw new IllegalArgumentException("La hora de entrega no puede estar vacía.");
        }
        try {
            LocalTime hora = LocalTime.parse(horaEntrega, FORMATO_HORA);//Convierte el texto recibido en un LocalTime usando el formato 24 horas hh:mm.

            if (hora.isBefore(HORA_APERTURUA) || hora.isAfter(HORA_CIERRE)) {//Verifica si la hora está antes o después de los horarios establecidos.
                throw new IllegalArgumentException("La hora de entrega o retiro debe estar entre las " + HORA_APERTURUA + " y las " + HORA_CIERRE + ".");
            }
            this.horaEntrega = horaEntrega;//Si el horario es válido, se guarda en el atributo.

        } catch (DateTimeParseException e) {//Captura el error si la hora es inválida.
            throw new IllegalArgumentException("Formato de hora inválido. Use el formato 24 horas hh:nn (ej: 14:30)");
        }

    }

    //MÉT. ABSTRACTOS:
    public abstract int getUnidades();//Obliga a las clases hijas a definir sus unidades.

    public abstract String getTipo();//Obliga a las clases hijas a definir su nombre de tipo.
}