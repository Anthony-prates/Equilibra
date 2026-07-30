package equilibra.dao;

import equilibra.model.Carteira;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CarteiraDAO {

    private static final List<Carteira> carteiras = new ArrayList<>();
    private static int proximoId = 1;

    public void inserir(Carteira carteira) {
        if (carteira.getId() == 0) {
            carteira.setId(proximoId++);
        }
        carteiras.add(carteira);
    }

    public List<Carteira> buscarPorUsuario(int usuarioId) {
        return carteiras.stream()
                .filter(c -> c.getUsuario() != null && c.getUsuario().getId() == usuarioId)
                .collect(Collectors.toList());
    }
}
