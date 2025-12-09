/**
 * Ejemplo 1: JDBC Básico
 * Conexión y consulta simple a base de datos
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Ejemplo01_JDBCBasico {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String usuario = "root";
        String password = "password";
        
        try {
            // Cargar driver
            Class.forName("com.mysql.jdbc.Driver");
            
            // Establecer conexión
            Connection conn = DriverManager.getConnection(url, usuario, password);
            
            // Crear statement
            Statement stmt = conn.createStatement();
            
            // Ejecutar query
            ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");
            
            // Procesar resultados
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Email: " + rs.getString("email"));
            }
            
            // Cerrar recursos
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


