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

    private boolean validarCampos(Usuario usuario) {
        return usuario != null
                && usuario.getNome() != null && !usuario.getNome().trim().isEmpty()
                && usuario.getEmail() != null && !usuario.getEmail().trim().isEmpty()
                && usuario.getSenha() != null && !usuario.getSenha().isEmpty();
    }
}
