package equilibra.service;

import equilibra.dao.CartaoDAO;
import equilibra.dao.CarteiraDAO;
import equilibra.dao.DespesaDAO;
import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.session.SessaoUsuario;
import java.util.List;

public class CarteiraService {

    private final CarteiraDAO carteiraDAO = new CarteiraDAO();
    private final CartaoDAO cartaoDAO = new CartaoDAO();
    private final DespesaDAO despesaDAO = new DespesaDAO();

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

    public void atualizar(Carteira carteira) {
        if (carteira == null || carteira.getNome() == null || carteira.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome da carteira.");
        }
        carteira.setNome(carteira.getNome().trim());
        carteiraDAO.atualizar(carteira);
    }

    public void remover(int id) {
        List<Cartao> cartoes = cartaoDAO.buscarPorCarteiraId(id);
        for (Cartao cartao : cartoes) {
            despesaDAO.removerPorCartao(cartao.getId());
            cartaoDAO.remover(cartao.getId());
        }
        carteiraDAO.remover(id);
    }
}
