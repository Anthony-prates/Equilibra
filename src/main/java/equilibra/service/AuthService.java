package equilibra.service;

import equilibra.model.Usuario;
import equilibra.repository.UsuarioRepository;
import equilibra.service.validacao.Limites;
import equilibra.util.SenhaUtil;
import java.util.regex.Pattern;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Pattern EMAIL_VALIDO = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private static final int TAMANHO_MINIMO_SENHA = 6;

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

        if (Limites.excede(nome, Limites.NOME)) {
            throw new IllegalArgumentException("O nome deve ter no máximo 100 caracteres.");
        }
        String emailLimpo = email.trim();
        if (emailLimpo.length() > Limites.EMAIL) {
            throw new IllegalArgumentException("O e-mail deve ter no máximo 150 caracteres.");
        }
        if (!EMAIL_VALIDO.matcher(emailLimpo).matches()) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
        if (senha.length() < TAMANHO_MINIMO_SENHA) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 6 caracteres.");
        }
        if (usuarioRepository.existePorEmail(emailLimpo)) {
            throw new IllegalArgumentException("Não foi possível cadastrar. Verifique os dados.");
        }

        Usuario usuario = new Usuario(nome.trim(), emailLimpo, SenhaUtil.hash(senha));
        usuarioRepository.inserir(usuario);
        usuario.setSenha(null);
        return usuario;
    }
}
