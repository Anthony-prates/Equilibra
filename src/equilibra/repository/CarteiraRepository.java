package equilibra.repository;

import equilibra.model.Carteira;
import java.util.List;

public interface CarteiraRepository {

    void inserir(Carteira carteira);

    List<Carteira> buscarPorUsuario(int usuarioId);

    void atualizar(Carteira carteira);

    void remover(int id);
}
