package equilibra.service;

import equilibra.dao.UsuarioDAO;
import equilibra.model.Usuario;

public class AuthService {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario login(String login, String senha) {
        return usuarioDAO.autenticar(login, senha);
    }

    public Usuario cadastrar(String nome, String email, String senha) {
        if (nome == null || nome.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }

        Usuario usuario = new Usuario(nome.trim(), email.trim(), senha);
        if (!usuarioDAO.inserir(usuario)) {
            throw new IllegalArgumentException("Não foi possível cadastrar. Verifique os dados.");
        }
        return usuario;
    }
}
