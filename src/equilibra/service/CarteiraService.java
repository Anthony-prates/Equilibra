package equilibra.service;

import equilibra.dao.CarteiraDAO;
import equilibra.model.Carteira;
import equilibra.session.SessaoUsuario;
import java.util.List;

public class CarteiraService {

    private final CarteiraDAO carteiraDAO = new CarteiraDAO();

    public List<Carteira> listarDoUsuario() {
        if (SessaoUsuario.getUsuarioLogado() == null) {
            throw new IllegalStateException("Usuário não autenticado.");
        }
        return carteiraDAO.buscarPorUsuario(SessaoUsuario.getUsuarioLogado().getId());
    }

    public Carteira criar(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome da carteira.");
        }
        if (SessaoUsuario.getUsuarioLogado() == null) {
            throw new IllegalStateException("Usuário não autenticado.");
        }

        Carteira carteira = new Carteira(nome.trim(), 0, SessaoUsuario.getUsuarioLogado());
        carteiraDAO.inserir(carteira);
        return carteira;
    }
}
