package equilibra.web;

import equilibra.model.Usuario;
import equilibra.service.AuthService;
import equilibra.web.auth.AuthInterceptor;
import equilibra.web.auth.NaoAutenticadoException;
import equilibra.web.auth.TokenStore;
import equilibra.web.dto.Dtos.AuthResponse;
import equilibra.web.dto.Dtos.CadastroRequest;
import equilibra.web.dto.Dtos.LoginRequest;
import equilibra.web.dto.Dtos.UsuarioResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final TokenStore tokens;

    public AuthController(AuthService authService, TokenStore tokens) {
        this.authService = authService;
        this.tokens = tokens;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest pedido) {
        Usuario usuario = authService.login(pedido.login(), pedido.senha());
        if (usuario == null) {
            throw new NaoAutenticadoException("Usuário ou senha inválidos.");
        }
        return new AuthResponse(tokens.criar(usuario), UsuarioResponse.de(usuario));
    }

    @PostMapping("/cadastro")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse cadastrar(@RequestBody CadastroRequest pedido) {
        return UsuarioResponse.de(authService.cadastrar(pedido.nome(), pedido.email(), pedido.senha()));
    }

    @GetMapping("/me")
    public UsuarioResponse eu(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario) {
        return UsuarioResponse.de(usuario);
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sair(@RequestAttribute(AuthInterceptor.ATRIBUTO_TOKEN) String token) {
        tokens.remover(token);
    }
}
