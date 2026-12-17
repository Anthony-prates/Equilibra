package equilibra.service;

import equilibra.model.Usuario;
import equilibra.repository.UsuarioRepository;
import equilibra.util.SenhaUtil;

public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario login(String login, String senha) {
        if (login == null || senha == null || login.trim().isEmpty() || senha.isEmpty()) {
            return null;
        }

        Usuario usuario = usuarioRepository.buscarPorLogin(login.trim());
        if (usuario == null || !SenhaUtil.verificar(senha, usuario.getSenha())) {
            return null;
        }
        usuario.setSenha(null);
        return usuario;
    }

    public Usuario cadastrar(String nome, String email, String senha) {
        if (nome == null || nome.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }

        String emailLimpo = email.trim();
        if (usuarioRepository.existePorEmail(emailLimpo)) {
            throw new IllegalArgumentException("Não foi possível cadastrar. Verifique os dados.");
        }

        Usuario usuario = new Usuario(nome.trim(), emailLimpo, SenhaUtil.hash(senha));
        usuarioRepository.inserir(usuario);
        usuario.setSenha(null);
        return usuario;
    }
}
