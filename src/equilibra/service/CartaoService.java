package equilibra.service;

import equilibra.dao.CartaoDAO;
import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.session.SessaoUsuario;
import java.util.List;

public class CartaoService {

    private final CartaoDAO cartaoDAO = new CartaoDAO();

    public List<Cartao> listarDaCarteira(Carteira carteira) {
        return cartaoDAO.buscarPorCarteira(carteira);
    }

    public Cartao criar(String nome, String tipo, double limite, int vencimentoFatura,
                        int melhorDiaCompra) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do cartão.");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o tipo do cartão.");
        }
        if (limite <= 0) {
            throw new IllegalArgumentException("Limite deve ser maior que zero.");
        }

        Carteira carteira = SessaoUsuario.getCarteiraSelecionada();
        if (carteira == null) {
            throw new IllegalStateException("Nenhuma carteira selecionada.");
        }

        Cartao cartao = new Cartao(nome.trim(), tipo.trim(), limite, carteira);
        cartao.setVencimentoFatura(vencimentoFatura);
        cartao.setMelhorDiaCompra(melhorDiaCompra);
        cartaoDAO.inserir(cartao);
        return cartao;
    }
}
