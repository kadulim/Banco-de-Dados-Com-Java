import connection.Database; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class register {
    public boolean inserir(Usuario usuario) {
        try(Connection connection = Database.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement("INSERT INTO users (nome, email, saldo) VALUES (?, ?, ?)")) {
            statement.setString(1, usuario.getNome());
            statement.setString(2, usuario.getEmail());
            statement.setDouble(3, usuario.getSaldo());
            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (RuntimeException ex) {
            System.err.println(ex.getMessage());
            return false;
        } catch (SQLException ex) {
            System.err.println("Erro ao inserir no banco: " + ex.getMessage());
            return false;
        }
    }
}