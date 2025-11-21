package org.example;


public class Main {
    public static void main(String[] args) {
        ReservaDAO HotelBudaPest = new ReservaDAO();
        Reserva r1 = new Reserva(
                "Juan Pérez",
                "Habitación 101",
                "2025-01-10",
                "2025-01-15",
                "450.00"
        );

        Reserva r2 = new Reserva(
                "María Gómez",
                "Habitación 205",
                "2025-02-05",
                "2025-02-09",
                "360.00"
        );

        Reserva r3 = new Reserva(
                "Carlos López",
                "Habitación 310",
                "2025-03-12",
                "2025-03-20",
                "720.00"
        );

        Reserva r4 = new Reserva(
                "Ana Rodríguez",
                "Habitación 118",
                "2025-04-01",
                "2025-04-03",
                "150.00"
        );

        HotelBudaPest.crearTabla();
        HotelBudaPest.insertar(r1);
        HotelBudaPest.insertar(r2);
        HotelBudaPest.insertar(r3);
        HotelBudaPest.insertar(r4);
        HotelBudaPest.listar();
        HotelBudaPest.actualizarPrecio(1,150);
        HotelBudaPest.eliminarreserva(3);
        HotelBudaPest.listar();

    }

}