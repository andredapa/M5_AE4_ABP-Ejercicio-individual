package com.web.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements ProductoDAO {
	  private String jdbcURL = "jdbc:mysql://localhost:3306/tu_base_datos";
	    private String jdbcUsername = "root";
	    private String jdbcPassword = "tu_contraseña";

	    private Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
	    }

	    @Override
	    public void crear(Producto producto) {
	        String sql = "INSERT INTO producto (nombre, precio, descripcion) VALUES (?, ?, ?)";
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setString(1, producto.getNombre());
	            ps.setDouble(2, producto.getPrecio());
	            ps.setString(3, producto.getDescripcion());
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public List<Producto> obtenerTodos() {
	        List<Producto> productos = new ArrayList<>();
	        String sql = "SELECT * FROM producto";
	        try (Connection conn = getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	                Producto p = new Producto(
	                        rs.getInt("id"),
	                        rs.getString("nombre"),
	                        rs.getDouble("precio"),
	                        rs.getString("descripcion")
	                );
	                productos.add(p);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return productos;
	    }

	    @Override
	    public void eliminar(int id) {
	        String sql = "DELETE FROM producto WHERE id=?";
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, id);
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

}
