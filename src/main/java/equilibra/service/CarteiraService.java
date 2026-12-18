package equilibra.service;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.service.validacao.Limites;
import equilibra.repository.CartaoRepository;
import equilibra.repository.CarteiraRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CarteiraService {

    private final CarteiraRepository carteiraRepository;
    private final CartaoRepository cartaoRepository;
    private final CartaoService cartaoService;

    public CarteiraService(CarteiraRepository carteiraRepository, CartaoRepository cartaoRepository,
                           CartaoService cartaoService) {
        this.carteiraRepository = carteiraRepository;
        this.cartaoRepository = cartaoRepository;
        this.cartaoService = cartaoService;
    }

    public List<Carteira> listarDoUsuario(Usuario usuario) {
        exigirUsuario(usuario);
        return carteiraRepository.buscarPorUsuario(usuario.getId());
    }

    public Carteira obter(Usuario usuario, int id) {
        exigirUsuario(usuario);
        Carteira carteira = carteiraRepository.buscarPorId(id);
        if (carteira == null || carteira.getUsuario().getId() != usuario.getId()) {
            throw new RecursoNaoEncontradoException("Carteira não encontrada.");
        }
        return carteira;
    }

    public Carteira criar(Usuario usuario, String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome da carteira.");
        }
        validarTamanho(nome);
        exigirUsuario(usuario);

        Carteira carteira = new Carteira(nome.trim(), usuario);
        carteiraRepository.inserir(carteira);
        return carteira;
    }

    public void atualizar(Carteira carteira) {
        if (carteira == null || carteira.getNome() == null || carteira.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome da carteira.");
        }
        validarTamanho(carteira.getNome());
        carteira.setNome(carteira.getNome().trim());
        carteiraRepository.atualizar(carteira);
    }

    private static void validarTamanho(String nome) {
        if (Limites.excede(nome, Limites.NOME)) {
            throw new IllegalArgumentException("O nome da carteira deve ter no máximo 100 caracteres.");
        }
    }

    @Transactional
    public void remover(int id) {
        for (Cartao cartao : cartaoRepository.buscarPorCarteiraId(id)) {
            cartaoService.remover(cartao.getId());
        }
        carteiraRepository.remover(id);
    }

    private void exigirUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalStateException("Usuário não autenticado.");
        }
    }
}
