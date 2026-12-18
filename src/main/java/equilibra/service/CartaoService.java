package equilibra.service;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.repository.CartaoRepository;
import equilibra.repository.DespesaRepository;
import equilibra.service.validacao.ValidadorCartao;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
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

    public Cartao obter(Usuario usuario, int id) {
        Cartao cartao = cartaoRepository.buscarPorId(id);
        if (cartao == null || usuario == null || cartao.getCarteira().getUsuario().getId() != usuario.getId()) {
            throw new RecursoNaoEncontradoException("Cartão não encontrado.");
        }
        return cartao;
    }

    public Cartao criar(Carteira carteira, String nome, String tipo, BigDecimal limite,
                        int vencimentoFatura, int melhorDiaCompra) {
        ValidadorCartao.validar(nome, tipo, limite, vencimentoFatura, melhorDiaCompra);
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
        ValidadorCartao.validar(cartao.getNome(), cartao.getTipo(), cartao.getLimite(),
                cartao.getVencimentoFatura(), cartao.getMelhorDiaCompra());
        cartao.setNome(cartao.getNome().trim());
        cartao.setTipo(cartao.getTipo().trim());
        cartaoRepository.atualizar(cartao);
    }

    @Transactional
    public void remover(int id) {
        despesaRepository.removerPorCartao(id);
        cartaoRepository.remover(id);
    }
}
