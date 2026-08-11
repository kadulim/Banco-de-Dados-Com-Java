import connection.Database; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class update {
    public boolean updateUsuário(Usuario usuario) {
        String sql = "UPDATE users SET nome = ?, saldo = ? WHERE email = ?";
        try(Connection connection = Database.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, usuario.getNome());
            statement.setDouble(2, usuario.getSaldo());
            statement.setString(3, usuario.getEmail());
            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (RuntimeException ex) {
            System.err.println(ex.getMessage());
            return false;
        } catch (SQLException ex) {
            System.err.println("Erro ao atualizar o banco: " + ex.getMessage());
            return false;
        }
    }
}