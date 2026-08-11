import connection.Database; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class delete {
    public boolean deletar(Usuario usuario){
        String sql = "DELETE FROM users WHERE email = ?";
        try(Connection connection = Database.getInstance().getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, usuario.getEmail());
            int rowsDeleted = statement.executeUpdate();
            return rowsDeleted > 0;
        } catch (RuntimeException ex) {
            System.err.println(ex.getMessage());
            return false;
        } catch (SQLException ex) {
            System.err.println("Erro ao deletar do banco: " + ex.getMessage());
            return false;
        }
    }
}
