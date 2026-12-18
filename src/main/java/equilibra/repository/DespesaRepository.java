package equilibra.repository;

import equilibra.model.DespesaFatura;
import java.util.List;

public interface DespesaRepository {

    void inserir(int cartaoId, DespesaFatura despesa);

    List<DespesaFatura> buscarPorCartaoId(int cartaoId);

    DespesaFatura buscarPorId(int id);

    void atualizar(DespesaFatura despesa);

    void remover(int id);

    void removerPorCartao(int cartaoId);
}
