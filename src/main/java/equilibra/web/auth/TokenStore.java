package equilibra.web.auth;

import equilibra.model.Usuario;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

/** Guarda em memória quem está logado. Ao reiniciar a API, todos precisam entrar de novo. */
@Component
public class TokenStore {

    private final Map<String, Usuario> sessoes = new ConcurrentHashMap<>();

    public String criar(Usuario usuario) {
        String token = UUID.randomUUID().toString();
        sessoes.put(token, usuario);
        return token;
    }

    public Usuario buscar(String token) {
        return token == null ? null : sessoes.get(token);
    }

    public void remover(String token) {
        if (token != null) {
            sessoes.remove(token);
        }
    }
}
