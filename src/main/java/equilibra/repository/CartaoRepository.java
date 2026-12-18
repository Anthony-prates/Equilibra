package equilibra.repository;

import equilibra.model.Cartao;
import java.util.List;

public interface CartaoRepository {

    void inserir(Cartao cartao);

    List<Cartao> buscarPorCarteiraId(int carteiraId);

    Cartao buscarPorId(int id);

    void atualizar(Cartao cartao);

    void remover(int id);
}
