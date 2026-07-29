import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsuarioDAO {

    private final ConectaDAO conectaDAO = new ConectaDAO();

    public boolean inserir(Usuario usuario) {
        if (!validarCampos(usuario)) {
            System.err.println("Erro: nome, e-mail e senha são obrigatórios.");
            return false;
        }

        String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";

        try (Connection conn = conectaDAO.connectDB()) {
            if (conn == null) {
                System.err.println("Erro: não foi possível conectar ao banco de dados.");
                return false;
            }

            String senhaHash = CriptografiaUtil.hashSenha(usuario.getSenha());

            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, usuario.getNome().trim());
                stmt.setString(2, usuario.getEmail().trim());
                stmt.setString(3, senhaHash);

                int linhasAfetadas = stmt.executeUpdate();
                if (linhasAfetadas == 0) {
                    return false;
                }

                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        usuario.setId(rs.getInt(1));
                    }
                }
            }

            return true;
        } catch (SQLException e) {
            if (e.getMessage() != null && e.getMessage().contains("Duplicate")) {
                System.err.println("Erro: e-mail já cadastrado.");
            } else {
                System.err.println("Erro UsuarioDAO: " + e.getMessage());
            }
            return false;
        }
    }

    private boolean validarCampos(Usuario usuario) {
        return usuario != null
                && usuario.getNome() != null && !usuario.getNome().trim().isEmpty()
                && usuario.getEmail() != null && !usuario.getEmail().trim().isEmpty()
                && usuario.getSenha() != null && !usuario.getSenha().isEmpty();
    }
}
