package dao;
import modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static javax.swing.UIManager.put;

public class ProductoDAO {
    private String url = "jdbc:sqlite:prueba.sqlite3";

    public void insertarProducto(Producto p)
    {
        try (Connection conn = DriverManager.getConnection(url)){
            String sql = "INSERT INTO productos (id, nombre, categoria, precio,stock)" +
                    " VALUES (?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, p.getId());
            pstmt.setString(2, p.getNombre());
            pstmt.setString(3, p.getCategoria());
            pstmt.setDouble(4, p.getPrecio());
            pstmt.setInt(5,p.getSotck());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
    }

    public void actualizarProducto(Producto p){
        try (Connection conn = DriverManager.getConnection(url)){
            String sql = "UPDATE productos SET nombre=?, categoria=?, precio=?, stock=? WHERE id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, p.getId());
            pstmt.setString(2, p.getNombre());
            pstmt.setString(3, p.getCategoria());
            pstmt.setDouble(4, p.getPrecio());
            pstmt.setInt(5,p.getSotck());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
    }
    public void eliminarProducto(Producto p){
        try (Connection conn = DriverManager.getConnection(url)){
            String sql = "DELETE FROM productos WHERE id= ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, p.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
    }
    public List<Producto> obtenerProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
                Producto p = new Producto(id, nombre, categoria, precio, stock);
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public Map<String,Double> ObtenernombreyprecioProductos() {
            Map<String, Double> productos = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT nombre,precio  FROM productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                productos.put(nombre,precio);
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public List<Producto> obtenerCategoriaElectronicaProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos WHERE CATEGORIA='Electrónica'";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public List<Producto> obtenerpreciomayorProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos WHERE precio > 100";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public List<Producto> obtenerstockmenorProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos WHERE stock < 10";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public List<Producto> obtenernombreconletraAProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos WHERE nombre LIKE '%a%'";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public List<Producto> obtenerPreciomenosamasProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos ORDER BY precio ASC ";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public List<Producto> obtenerStockmasamenosProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos ORDER BY stock DESC ";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public List<Producto> obtener3Productosmascaros() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM productos ORDER BY precio LIMIT 3 ";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }
    public double obtenerPreciomedioProductos() {
        double precio = 0.0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT AVG(precio) FROM productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
               precio = rs.getDouble("AVG(precio)");
            }

        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return precio;
    }
    public double obtenertotalProductos() {
        double total = 0.0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT COUNT(*) FROM productos  ";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
           if (rs.next()) {
               total = rs.getDouble("COUNT(*)");
           }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return total;
    }
    public double obtenerPrecioMaxProductos() {
        double max = 0.0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT MAX(precio) FROM  productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                max = rs.getDouble("MAX(precio)");
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return max;
    }
    public double obtenerPrecioMinProductos() {
        double min = 0.0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT MIN(precio) FROM productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
           if (rs.next()) {
               min = rs.getDouble("MIN(precio)");
           }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return min;
    }
    public Map<String, Integer> obtenerProductosPorCategoria() {
        Map<String, Integer> categorias = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT categoria,COUNT(*) AS total FROM productos GROUP BY categoria";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String categoria = rs.getString("categoria");
                int precio = rs.getInt("precio");
               put(categorias, precio);
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return categorias;
    }

    public List<String> obtenercategoriaspreciomayor100Productos() {
        List<String> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT categoria FROM productos GROUP BY categoria HAVING AVG(precio) > 100";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String categoria = rs.getString("categoria");
               obtenercategoriaspreciomayor100Productos();
                productos.add(categoria);
            }
        } catch (SQLException e) {
            System.out.println("Error" + e.getMessage());
        }
        return productos;
    }


}
