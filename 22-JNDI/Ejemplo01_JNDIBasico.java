/**
 * Ejemplo 1: JNDI Básico
 * Buscar recursos usando JNDI
 */
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class Ejemplo01_JNDIBasico {
    public static void main(String[] args) {
        try {
            // Crear contexto inicial
            InitialContext ctx = new InitialContext();
            
            // Buscar DataSource
            DataSource ds = (DataSource) ctx.lookup("java:comp/env/jdbc/MyDB");
            
            // Usar DataSource
            try (Connection conn = ds.getConnection()) {
                System.out.println("Conexión obtenida desde JNDI");
            }
            
        } catch (NamingException | SQLException e) {
            e.printStackTrace();
        }
    }
}


