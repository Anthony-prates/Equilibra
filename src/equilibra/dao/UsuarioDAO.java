package equilibra.dao;

import equilibra.model.Usuario;
import equilibra.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsuarioDAO {

    public boolean inserir(Usuario usuario) {
        if (!validarCampos(usuario)) {
            return false;
        }

        String email = usuario.getEmail().trim();
        if (emailExiste(email)) {
            return false;
        }

        String sql = "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, usuario.getNome().trim());
            stmt.setString(2, email);
            stmt.setString(3, usuario.getSenha());
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    usuario.setId(keys.getInt(1));
                }
            }
            return true;
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao cadastrar usuário.", ex);
        }
    }

    public Usuario autenticar(String login, String senha) {
        if (login == null || senha == null || login.trim().isEmpty() || senha.isEmpty()) {
            return null;
        }

        String sql = "SELECT id, nome, email, senha FROM usuario "
                + "WHERE (LOWER(nome) = LOWER(?) OR LOWER(email) = LOWER(?)) AND senha = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String loginBusca = login.trim();
            stmt.setString(1, loginBusca);
            stmt.setString(2, loginBusca);
            stmt.setString(3, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao autenticar usuário.", ex);
        }
        return null;
    }

    private boolean emailExiste(String email) {
        String sql = "SELECT 1 FROM usuario WHERE LOWER(email) = LOWER(?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao verificar e-mail.", ex);
        }
    }

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("id"));
        usuario.setNome(rs.getString("nome"));
        usuario.setEmail(rs.getString("email"));
        usuario.setSenha(rs.getString("senha"));
        return usuario;
    }

    private boolean validarCampos(Usuario usuario) {
        return usuario != null
                && usuario.getNome() != null && !usuario.getNome().trim().isEmpty()
                && usuario.getEmail() != null && !usuario.getEmail().trim().isEmpty()
                && usuario.getSenha() != null && !usuario.getSenha().isEmpty();
    }
}
