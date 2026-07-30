package equilibra.dao;

import equilibra.model.Cartao;
import equilibra.model.dto.DespesaFatura;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DespesaDAO {

    private static final Map<Integer, List<DespesaFatura>> despesasPorCartao = new HashMap<>();

    public void inserir(Cartao cartao, DespesaFatura despesa) {
        if (cartao == null) {
            return;
        }
        despesasPorCartao
                .computeIfAbsent(cartao.getId(), id -> new ArrayList<>())
                .add(despesa);
    }

    public List<DespesaFatura> buscarPorCartao(Cartao cartao) {
        if (cartao == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(despesasPorCartao.getOrDefault(cartao.getId(), new ArrayList<>()));
    }
}
