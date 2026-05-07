package dao;

import conexion.Conexion;
import modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;

public class ClienteDAO {

    Connection con = Conexion.conectar();

    public void insertar(Cliente c) {
        try {
            String sql = "INSERT INTO clientes VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, c.getId());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getCorreo());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Cliente> listar() {
        ArrayList<Cliente> lista = new ArrayList<>();
        try {
            String sql = "SELECT * FROM clientes";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Cliente c = new Cliente(
                    rs.getInt("ID"),
                    rs.getString("NOMBRE"),
                    rs.getString("CORREO")
                );
                lista.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}