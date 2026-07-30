package equilibra.service;

import equilibra.dao.UsuarioDAO;
import equilibra.model.Usuario;
import equilibra.session.SessaoUsuario;

public class AuthService {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final DadosIniciaisService dadosIniciaisService = new DadosIniciaisService();

    public Usuario login(String login, String senha) {
        Usuario usuario = usuarioDAO.autenticar(login, senha);
        if (usuario != null) {
            SessaoUsuario.iniciarSessao(usuario);
            dadosIniciaisService.carregarMockSeNecessario(usuario);
        }
        return usuario;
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
