package equilibra.web.auth;

import equilibra.model.Usuario;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/** Exige o cabeçalho "Authorization: Bearer token" nas rotas protegidas. */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    public static final String ATRIBUTO_USUARIO = "usuario";
    public static final String ATRIBUTO_TOKEN = "token";

    private final TokenStore tokens;

    public AuthInterceptor(TokenStore tokens) {
        this.tokens = tokens;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }
        String token = extrairToken(request.getHeader("Authorization"));
        Usuario usuario = tokens.buscar(token);
        if (usuario == null) {
            throw new NaoAutenticadoException("Sessão expirada. Faça login novamente.");
        }
        request.setAttribute(ATRIBUTO_USUARIO, usuario);
        request.setAttribute(ATRIBUTO_TOKEN, token);
        return true;
    }

    private String extrairToken(String cabecalho) {
        if (cabecalho != null && cabecalho.startsWith("Bearer ")) {
            return cabecalho.substring("Bearer ".length()).trim();
        }
        return null;
    }
}
