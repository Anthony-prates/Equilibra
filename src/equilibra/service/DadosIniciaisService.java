package equilibra.service;

import equilibra.dao.CartaoDAO;
import equilibra.dao.CarteiraDAO;
import equilibra.dao.DespesaDAO;
import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.model.dto.DespesaFatura;

public class DadosIniciaisService {

    private static boolean dadosMockInicializados = false;

    private final CarteiraDAO carteiraDAO = new CarteiraDAO();
    private final CartaoDAO cartaoDAO = new CartaoDAO();
    private final DespesaDAO despesaDAO = new DespesaDAO();

    public void carregarMockSeNecessario(Usuario usuario) {
        if (dadosMockInicializados || usuario == null) {
            return;
        }

        Carteira carteira = new Carteira("Minha Carteira Teste", 0, usuario);
        carteiraDAO.inserir(carteira);

        Cartao cartao = new Cartao("Nubank", "Crédito", 3500, carteira);
        cartao.setVencimentoFatura(14);
        cartao.setMelhorDiaCompra(7);
        cartaoDAO.inserir(cartao);

        despesaDAO.inserir(cartao, new DespesaFatura(
                "Aluguel", 1500, 300, 5, "Compra", "10/07/2026"));

        dadosMockInicializados = true;
    }
}
