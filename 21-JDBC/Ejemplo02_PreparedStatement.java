/**
 * Ejemplo 2: PreparedStatement
 * Consultas parametrizadas para prevenir SQL Injection
 */
import java.sql.*;

public class Ejemplo02_PreparedStatement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String usuario = "root";
        String password = "password";
        
        try (Connection conn = DriverManager.getConnection(url, usuario, password)) {
            // PreparedStatement con parámetros
            String sql = "SELECT * FROM usuarios WHERE nombre = ? AND edad > ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, "Juan");
            pstmt.setInt(2, 18);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                System.out.println(rs.getString("nombre"));
            }
            
            // Insertar con PreparedStatement
            sql = "INSERT INTO usuarios (nombre, email) VALUES (?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "Ana");
            pstmt.setString(2, "ana@example.com");
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


