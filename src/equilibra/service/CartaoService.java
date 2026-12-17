package equilibra.service;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.repository.CartaoRepository;
import equilibra.repository.DespesaRepository;
import equilibra.service.validacao.ValidadorCartao;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartaoService {

    private final CartaoRepository cartaoRepository;
    private final DespesaRepository despesaRepository;

    public CartaoService(CartaoRepository cartaoRepository, DespesaRepository despesaRepository) {
        this.cartaoRepository = cartaoRepository;
        this.despesaRepository = despesaRepository;
    }

    public List<Cartao> listarDaCarteira(Carteira carteira) {
        if (carteira == null) {
            return new ArrayList<>();
        }
        return cartaoRepository.buscarPorCarteiraId(carteira.getId());
    }

    public Cartao criar(Carteira carteira, String nome, String tipo, BigDecimal limite,
                        int vencimentoFatura, int melhorDiaCompra) {
        ValidadorCartao.validar(nome, tipo, limite);
        if (carteira == null) {
            throw new IllegalStateException("Nenhuma carteira selecionada.");
        }

        Cartao cartao = new Cartao(nome.trim(), tipo.trim(), limite, carteira);
        cartao.setVencimentoFatura(vencimentoFatura);
        cartao.setMelhorDiaCompra(melhorDiaCompra);
        cartaoRepository.inserir(cartao);
        return cartao;
    }

    public void atualizar(Cartao cartao) {
        if (cartao == null) {
            throw new IllegalArgumentException("Informe o nome do cartão.");
        }
        ValidadorCartao.validar(cartao.getNome(), cartao.getTipo(), cartao.getLimite());
        cartao.setNome(cartao.getNome().trim());
        cartao.setTipo(cartao.getTipo().trim());
        cartaoRepository.atualizar(cartao);
    }

    public void remover(int id) {
        despesaRepository.removerPorCartao(id);
        cartaoRepository.remover(id);
    }
}
