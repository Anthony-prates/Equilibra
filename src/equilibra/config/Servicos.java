package equilibra.config;

import equilibra.dao.CartaoDAO;
import equilibra.dao.CarteiraDAO;
import equilibra.dao.DespesaDAO;
import equilibra.dao.UsuarioDAO;
import equilibra.service.AuthService;
import equilibra.service.CartaoService;
import equilibra.service.CarteiraService;
import equilibra.service.FaturaService;

public final class Servicos {

    private static final UsuarioDAO USUARIO_DAO = new UsuarioDAO();
    private static final CarteiraDAO CARTEIRA_DAO = new CarteiraDAO();
    private static final CartaoDAO CARTAO_DAO = new CartaoDAO();
    private static final DespesaDAO DESPESA_DAO = new DespesaDAO();

    private static final AuthService AUTH = new AuthService(USUARIO_DAO);
    private static final CartaoService CARTAO = new CartaoService(CARTAO_DAO, DESPESA_DAO);
    private static final CarteiraService CARTEIRA = new CarteiraService(CARTEIRA_DAO, CARTAO_DAO, CARTAO);
    private static final FaturaService FATURA = new FaturaService(DESPESA_DAO);

    private Servicos() {
    }

    public static AuthService auth() {
        return AUTH;
    }

    public static CarteiraService carteira() {
        return CARTEIRA;
    }

    public static CartaoService cartao() {
        return CARTAO;
    }

    public static FaturaService fatura() {
        return FATURA;
    }
}
