package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS reserva (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "cliente TEXT NOT NULL, " +
                "habitacion TEXT NOT NULL, " +
                "fecha_entrada TEXT NOT NULL, " +
                "fecha_salida TEXT NOT NULL, " +
                "precio_total REAL NOT NULL" +
                ");";

        try (Connection conn = Conexion.conectar();
             Statement st = conn.createStatement()) {
            st.execute(sql);
            System.out.println("Tabla 'reserva' creada (si no existía).");
        } catch (SQLException e) {
            System.out.println("Error creando tabla: " + e.getMessage());
        }
    }

    public void insertar(Reserva reserva) {
        String sql = "INSERT INTO reserva (cliente, habitacion, fecha_entrada, fecha_salida, precio_total) VALUES (?,?,?,?,?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, reserva.getCliente());
            ps.setString(2, reserva.getHabitacion());
            ps.setString(3, reserva.getFechaEntr());
            ps.setString(4, reserva.getFechaSal());
            ps.setString(5, reserva.getPrecioTotal());

            ps.executeUpdate();
            System.out.println("Insertado cliente: " + reserva.getCliente());

        } catch (SQLException e) {
            System.out.println("Error insertando reserva: " + e.getMessage());
        }
    }

    public void listar(){
        List<Reserva> listaReserva = new ArrayList<>();
        String sql = "SELECT cliente, habitacion, fecha_entrada, fecha_salida, precio_total FROM reserva";

        try(Connection conn = Conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Reserva r = new Reserva(
                        rs.getString("cliente"),
                        rs.getString("habitacion"),
                        rs.getString("fecha_entrada"),
                        rs.getString("fecha_salida"),
                        rs.getString("precio_total")
                );
                listaReserva.add(r);
            }

        } catch (SQLException e) {
            System.out.println("Error listando reservas: " + e.getMessage());
        }

        for (Reserva r : listaReserva) {
            System.out.println(r);
        }
    }

    public void actualizarPrecio(int id, double nuevoPrecio){
        String sql = "UPDATE reserva SET precio_total = ? WHERE id = ?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, nuevoPrecio);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Precio actualizado para id=" + id);

        } catch (SQLException e) {
            System.out.println("Error actualizando precio: " + e.getMessage());
        }
    }

    public void eliminarreserva(int id){
        String sql = "DELETE FROM reserva WHERE id = ?";

        try(Connection conn = Conexion.conectar();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Reserva id=" + id + " eliminada.");
            } else {
                System.out.println("No se encontró reserva con id=" + id);
            }

        } catch (SQLException e) {
            System.out.println("Error eliminando reserva: " + e.getMessage());
        }
    }
}

