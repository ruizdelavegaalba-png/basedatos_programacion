package dao;

import modelo.Alumno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {
    private String url = "jdbc:sqlite:prueba.sqlite3";

    public  void insertarAlumno(Alumno a) {
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "INSERT INTO alumnos (nombre, edad) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, a.getNombre());
            pstmt.setInt(2, a.getEdad());
            pstmt.executeUpdate();
        }catch (SQLException e){
            System.out.println("Error" + e.getMessage());
        }

    }
    List<Alumno> alumnos = new ArrayList<>();
    public List<Alumno> ObtenerAlumnos(){
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "SELECT * FROM alumnos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                Alumno a1 = new Alumno(nombre, edad);
                alumnos.add(a1);

            }
        }catch (SQLException e){
            System.out.println("Error" + e.getMessage());
        }
        return alumnos;
    }
}
