package dao;

import conexion.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.cliente;

public class ClienteDAO {

    public boolean insertar(cliente c) {
        String sql = "INSERT INTO CLIENTES (cedula, nombre, telefono, metodo_pago) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getCedula());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getMetodoPago());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<cliente> listar() {
        List<cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM CLIENTES";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new cliente(
                    rs.getInt("cedula"),
                    rs.getString("nombre"),
                    rs.getString("telefono"),
                    rs.getString("metodo_pago")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizar(cliente c) {
        String sql = "UPDATE CLIENTES SET nombre=?, telefono=?, metodo_pago=? WHERE cedula=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getTelefono());
            ps.setString(3, c.getMetodoPago());
            ps.setInt(4, c.getCedula());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int cedula) {
        String sql = "DELETE FROM CLIENTES WHERE cedula = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cedula);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}