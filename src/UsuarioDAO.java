import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private static final List<Usuario> usuarios = new ArrayList<>();
    private static int proximoId = 1;

    public boolean inserir(Usuario usuario) {
        if (!validarCampos(usuario)) {
            System.err.println("Erro: nome, e-mail e senha são obrigatórios.");
            return false;
        }

        String email = usuario.getEmail().trim();

        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                System.err.println("Erro: e-mail já cadastrado.");
                return false;
            }
        }

        usuario.setNome(usuario.getNome().trim());
        usuario.setEmail(email);
        usuario.setId(proximoId++);
        usuarios.add(usuario);

        return true;
    }

    public Usuario autenticar(String login, String senha) {
        if (login == null || senha == null || login.trim().isEmpty() || senha.isEmpty()) {
            return null;
        }

        String loginBusca = login.trim();

        for (Usuario u : usuarios) {
            boolean loginValido = u.getNome().equalsIgnoreCase(loginBusca)
                    || u.getEmail().equalsIgnoreCase(loginBusca);
            if (loginValido && u.getSenha().equals(senha)) {
                return u;
            }
        }

        return null;
    }

    private boolean validarCampos(Usuario usuario) {
        return usuario != null
                && usuario.getNome() != null && !usuario.getNome().trim().isEmpty()
                && usuario.getEmail() != null && !usuario.getEmail().trim().isEmpty()
                && usuario.getSenha() != null && !usuario.getSenha().isEmpty();
    }
}
