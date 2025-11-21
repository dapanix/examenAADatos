package org.example;

public class Reserva {
    private String cliente;
    private String habitacion;
    private String fechaEntr;
    private String fechaSal;
    private String PrecioTotal;

    public Reserva(String cliente, String habitacion, String fechaEntr, String fechaSal, String precioTotal) {
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.fechaEntr = fechaEntr;
        this.fechaSal = fechaSal;
        PrecioTotal = precioTotal;
    }

    public String getCliente() {
        return cliente;
    }

    public String getHabitacion() {
        return habitacion;
    }

    public String getFechaEntr() {
        return fechaEntr;
    }

    public String getFechaSal() {
        return fechaSal;
    }

    public String getPrecioTotal() {
        return PrecioTotal;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "cliente='" + cliente + '\'' +
                ", habitacion='" + habitacion + '\'' +
                ", fechaEntr='" + fechaEntr + '\'' +
                ", fechaSal='" + fechaSal + '\'' +
                ", PrecioTotal=" + PrecioTotal +
                '}';
    }
}
