package equilibra.repository;

import equilibra.model.Carteira;
import java.util.List;

public interface CarteiraRepository {

    void inserir(Carteira carteira);

    List<Carteira> buscarPorUsuario(int usuarioId);

    Carteira buscarPorId(int id);

    void atualizar(Carteira carteira);

    void remover(int id);
}
