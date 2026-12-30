import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class conectaDAO {

    public Connection connectDB() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/uc11?serverTimezone=America/Sao_Paulo";
        String usuario = "root";

        JPasswordField campo = new JPasswordField();

        JOptionPane.showConfirmDialog(null, campo,
                "Senha do MySQL",
                JOptionPane.OK_CANCEL_OPTION);

        String senha = new String(campo.getPassword());

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    url, usuario, senha);

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Driver MySQL não encontrado: " + e.getMessage());
            throw new SQLException(e);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro MySQL: " + e.getMessage()
                    + "\nCódigo: " + e.getErrorCode()
                    + "\nEstado: " + e.getSQLState());

            throw e;
        }
    }
}