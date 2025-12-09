/**
 * Ejemplo 3: Transacciones
 * Manejo de transacciones en JDBC
 */
import java.sql.*;

public class Ejemplo03_Transacciones {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        
        try (Connection conn = DriverManager.getConnection(url, "root", "password")) {
            // Desactivar auto-commit
            conn.setAutoCommit(false);
            
            try {
                // Operación 1
                PreparedStatement pstmt1 = conn.prepareStatement(
                    "UPDATE cuenta SET saldo = saldo - ? WHERE id = ?");
                pstmt1.setDouble(1, 100.0);
                pstmt1.setInt(2, 1);
                pstmt1.executeUpdate();
                
                // Operación 2
                PreparedStatement pstmt2 = conn.prepareStatement(
                    "UPDATE cuenta SET saldo = saldo + ? WHERE id = ?");
                pstmt2.setDouble(1, 100.0);
                pstmt2.setInt(2, 2);
                pstmt2.executeUpdate();
                
                // Commit si todo está bien
                conn.commit();
                System.out.println("Transacción completada");
                
            } catch (SQLException e) {
                // Rollback en caso de error
                conn.rollback();
                System.out.println("Transacción revertida: " + e.getMessage());
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


