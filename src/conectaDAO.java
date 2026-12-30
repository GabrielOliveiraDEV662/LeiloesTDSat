import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectaDAO {
    public Connection connectDB() throws SQLException {
        String usuario = System.getenv().getOrDefault("UC11_USER", "root");
        String senha = System.getenv().getOrDefault("UC11_PASSWORD", "");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/uc11", usuario, senha);
    }
}
