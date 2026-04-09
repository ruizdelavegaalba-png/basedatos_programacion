import dao.ProductoDAO;
import modelo.Producto;

import java.sql.*;
import java.util.Scanner;

import static sun.tools.jconsole.Messages.CREATE;

public class Main {
    public static <TABLE, KEY, INTEGER, nombre, precio, stock, categoria> void main(String[] args) {
        ProductoDAO productoDAO = new ProductoDAO();
        System.out.println(productoDAO.obtenerstockmenorProductos());
    }
}