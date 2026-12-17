package equilibra.service;

import equilibra.dao.CartaoDAO;
import equilibra.dao.DespesaDAO;
import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.service.validacao.ValidadorCartao;
import java.util.List;

public class CartaoService {

    private final CartaoDAO cartaoDAO = new CartaoDAO();
    private final DespesaDAO despesaDAO = new DespesaDAO();

    public List<Cartao> listarDaCarteira(Carteira carteira) {
        return cartaoDAO.buscarPorCarteira(carteira);
    }

    public Cartao criar(Carteira carteira, String nome, String tipo, double limite, int vencimentoFatura,
                        int melhorDiaCompra) {
        ValidadorCartao.validar(nome, tipo, limite);

        if (carteira == null) {
            throw new IllegalStateException("Nenhuma carteira selecionada.");
        }

        Cartao cartao = new Cartao(nome.trim(), tipo.trim(), limite, carteira);
        cartao.setVencimentoFatura(vencimentoFatura);
        cartao.setMelhorDiaCompra(melhorDiaCompra);
        cartaoDAO.inserir(cartao);
        return cartao;
    }

    public void atualizar(Cartao cartao) {
        if (cartao == null) {
            throw new IllegalArgumentException("Informe o nome do cartão.");
        }
        ValidadorCartao.validar(cartao.getNome(), cartao.getTipo(), cartao.getLimite());
        cartao.setNome(cartao.getNome().trim());
        cartao.setTipo(cartao.getTipo().trim());
        cartaoDAO.atualizar(cartao);
    }

    public void remover(int id) {
        despesaDAO.removerPorCartao(id);
        cartaoDAO.remover(id);
    }
}
