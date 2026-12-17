package equilibra.service;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.repository.CartaoRepository;
import equilibra.repository.CarteiraRepository;
import java.util.List;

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

    public Carteira criar(Usuario usuario, String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome da carteira.");
        }
        exigirUsuario(usuario);

        Carteira carteira = new Carteira(nome.trim(), usuario);
        carteiraRepository.inserir(carteira);
        return carteira;
    }

    public void atualizar(Carteira carteira) {
        if (carteira == null || carteira.getNome() == null || carteira.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome da carteira.");
        }
        carteira.setNome(carteira.getNome().trim());
        carteiraRepository.atualizar(carteira);
    }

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
