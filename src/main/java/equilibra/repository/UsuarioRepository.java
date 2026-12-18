package equilibra.repository;

import equilibra.model.Usuario;

public interface UsuarioRepository {

    void inserir(Usuario usuario);

    boolean existePorEmail(String email);

    Usuario buscarPorLogin(String login);
}
