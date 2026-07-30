package equilibra.dao;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CartaoDAO {

    private static final Map<Integer, List<Cartao>> cartoesPorCarteira = new HashMap<>();
    private static int proximoId = 1;

    public void inserir(Cartao cartao) {
        if (cartao.getCarteira() == null) {
            return;
        }
        if (cartao.getId() == 0) {
            cartao.setId(proximoId++);
        }
        cartoesPorCarteira
                .computeIfAbsent(cartao.getCarteira().getId(), id -> new ArrayList<>())
                .add(cartao);
    }

    public List<Cartao> buscarPorCarteira(Carteira carteira) {
        if (carteira == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(cartoesPorCarteira.getOrDefault(carteira.getId(), new ArrayList<>()));
    }
}
