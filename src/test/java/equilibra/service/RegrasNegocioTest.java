package equilibra.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.DespesaFatura;
import equilibra.model.Usuario;
import equilibra.support.RepositoriosEmMemoria;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Regras de negócio dos services, executadas com repositórios em memória (sem banco). */
public class RegrasNegocioTest {

    private RepositoriosEmMemoria.Carteiras carteiras;
    private RepositoriosEmMemoria.Cartoes cartoes;
    private RepositoriosEmMemoria.Despesas despesas;
    private FaturaService fatura;
    private CartaoService cartaoService;
    private CarteiraService carteiraService;
    private Usuario usuario;
    private Carteira carteira;
    private Cartao cartao;

    @BeforeEach
    public void montarCenario() {
        carteiras = new RepositoriosEmMemoria.Carteiras();
        cartoes = new RepositoriosEmMemoria.Cartoes();
        despesas = new RepositoriosEmMemoria.Despesas();
        ZoneId zona = ZoneId.of("America/Sao_Paulo");
        Clock relogio = Clock.fixed(LocalDate.of(2026, 3, 10).atStartOfDay(zona).toInstant(), zona);
        fatura = new FaturaService(despesas, relogio);
        cartaoService = new CartaoService(cartoes, despesas);
        carteiraService = new CarteiraService(carteiras, cartoes, cartaoService);
        usuario = new Usuario("Teste", "teste@email.com", "x");
        usuario.setId(1);
        carteira = carteiraService.criar(usuario, "Pessoal");
        cartao = cartaoService.criar(carteira, "Nubank", "Crédito", new BigDecimal("5000"), 10, 3);
    }

    @Test
    public void limiteUtilizadoEDisponivel() {
        assertEquals(BigDecimal.ZERO, fatura.calcularLimiteUtilizado(cartao));
        fatura.registrarDespesa(cartao, "Mercado", new BigDecimal("250.50"), "Alimentação", false, 1);
        fatura.registrarDespesa(cartao, "Notebook", new BigDecimal("1000.00"), "Compra", true, 3);
        assertEquals(new BigDecimal("1250.50"), fatura.calcularLimiteUtilizado(cartao));
        assertEquals(new BigDecimal("3749.50"), fatura.calcularLimiteDisponivel(cartao));
        assertEquals(BigDecimal.ZERO, fatura.calcularLimiteDisponivel(null));
    }

    @Test
    public void despesaParceladaGuardaValorDaParcelaEDataDeHoje() {
        DespesaFatura d = fatura.registrarDespesa(cartao, "Notebook", new BigDecimal("1000"), "Compra", true, 3);
        assertEquals(new BigDecimal("333.33"), d.getValorParcela());
        assertEquals(LocalDate.of(2026, 3, 10), d.getData());
    }

    @Test
    public void despesaNaoParceladaIgnoraAQuantidadeDeParcelas() {
        DespesaFatura d = fatura.registrarDespesa(cartao, "Cinema", BigDecimal.TEN, "Lazer", false, 5);
        assertEquals(1, d.getParcelas());
    }

    @Test
    public void despesaInvalidaNaoEhRegistrada() {
        assertMensagem("Preencha a descrição.",
                () -> fatura.registrarDespesa(cartao, " ", BigDecimal.TEN, "Lazer", false, 1));
        assertMensagem("Valor deve ser maior que zero.",
                () -> fatura.registrarDespesa(cartao, "Cinema", BigDecimal.ZERO, "Lazer", false, 1));
        assertMensagem("Selecione uma categoria.",
                () -> fatura.registrarDespesa(cartao, "Cinema", BigDecimal.TEN, "", false, 1));
        assertMensagem("Quantidade de parcelas inválida.",
                () -> fatura.registrarDespesa(cartao, "Cinema", BigDecimal.TEN, "Lazer", true, 0));
        assertEquals(0, despesas.total());
    }

    @Test
    public void cartaoInvalidoNaoEhCriado() {
        assertMensagem("Informe o nome do cartão.",
                () -> cartaoService.criar(carteira, "", "Crédito", BigDecimal.TEN, 10, 3));
        assertMensagem("Limite deve ser maior que zero.",
                () -> cartaoService.criar(carteira, "Nubank", "Crédito", BigDecimal.ZERO, 10, 3));
        assertMensagem("O vencimento da fatura deve ser um dia entre 1 e 31.",
                () -> cartaoService.criar(carteira, "Nubank", "Crédito", BigDecimal.TEN, 40, 3));
        assertMensagem("Nenhuma carteira selecionada.",
                () -> cartaoService.criar(null, "Nubank", "Crédito", BigDecimal.TEN, 10, 3));
    }

    @Test
    public void despesasVemDoMaisRecenteParaOMaisAntigo() {
        despesas.inserir(cartao.getId(), despesa("Janeiro", LocalDate.of(2026, 1, 20)));
        despesas.inserir(cartao.getId(), despesa("Dezembro 2025", LocalDate.of(2025, 12, 5)));
        despesas.inserir(cartao.getId(), despesa("Fevereiro", LocalDate.of(2026, 2, 1)));
        List<DespesaFatura> lista = fatura.listarDespesas(cartao);
        assertEquals("Fevereiro", lista.get(0).getDescricao());
        assertEquals("Janeiro", lista.get(1).getDescricao());
        assertEquals("Dezembro 2025", lista.get(2).getDescricao());
    }

    @Test
    public void buscaPorDescricaoOuCategoriaIgnoraMaiusculas() {
        fatura.registrarDespesa(cartao, "Mercado Central", BigDecimal.TEN, "Alimentação", false, 1);
        fatura.registrarDespesa(cartao, "Cinema", BigDecimal.TEN, "Lazer", false, 1);
        assertEquals(1, fatura.buscar(cartao, "mercado").size());
        assertEquals(1, fatura.buscar(cartao, "LAZER").size());
        assertEquals(1, fatura.buscar(cartao, "alimentacao").size());
        assertEquals(2, fatura.buscar(cartao, "  ").size());
    }

    @Test
    public void excluirCartaoEExcluirCarteiraApagamTudoQueDependeDeles() {
        fatura.registrarDespesa(cartao, "Mercado", BigDecimal.TEN, "Alimentação", false, 1);
        fatura.registrarDespesa(cartao, "Cinema", BigDecimal.TEN, "Lazer", false, 1);
        Cartao outro = cartaoService.criar(carteira, "Itaú", "Débito", new BigDecimal("500"), 5, 1);
        fatura.registrarDespesa(outro, "Padaria", BigDecimal.ONE, "Alimentação", false, 1);

        cartaoService.remover(cartao.getId());
        assertEquals(1, despesas.total());
        assertEquals(1, cartoes.total());

        carteiraService.remover(carteira.getId());
        assertEquals(0, cartoes.total());
        assertEquals(0, despesas.total());
        assertEquals(0, carteiras.total());
    }

    @Test
    public void usuarioSoEnxergaAsPropriasCarteirasECartoes() {
        Usuario outroUsuario = new Usuario("Outro", "outro@email.com", "x");
        outroUsuario.setId(2);
        assertEquals(carteira.getId(), carteiraService.obter(usuario, carteira.getId()).getId());
        assertEquals(cartao.getId(), cartaoService.obter(usuario, cartao.getId()).getId());
        assertThrows(RecursoNaoEncontradoException.class, () -> carteiraService.obter(outroUsuario, carteira.getId()));
        assertThrows(RecursoNaoEncontradoException.class, () -> cartaoService.obter(outroUsuario, cartao.getId()));
        assertThrows(RecursoNaoEncontradoException.class, () -> carteiraService.obter(usuario, 999));
        assertThrows(RecursoNaoEncontradoException.class, () -> cartaoService.obter(usuario, 999));
    }

    @Test
    public void despesaInexistenteLancaNaoEncontrado() {
        assertThrows(RecursoNaoEncontradoException.class, () -> fatura.obterDespesa(999));
    }

    @Test
    public void cadastroELogin() {
        RepositoriosEmMemoria.Usuarios repo = new RepositoriosEmMemoria.Usuarios();
        AuthService auth = new AuthService(repo);

        Usuario novo = auth.cadastrar("Maria", "maria@email.com", "segredo");
        assertTrue(novo.getId() > 0);
        assertNull(novo.getSenha());
        assertNotEquals("segredo", repo.buscarPorLogin("maria@email.com").getSenha());

        assertNotNull(auth.login("maria@email.com", "segredo"));
        assertNotNull(auth.login("maria", "segredo"));
        assertNull(auth.login("maria@email.com", "errada"));
        assertNull(auth.login("ninguem", "segredo"));
        assertNull(auth.login("", ""));
    }

    @Test
    public void cadastroInvalidoEhRecusado() {
        AuthService auth = new AuthService(new RepositoriosEmMemoria.Usuarios());
        auth.cadastrar("Maria", "maria@email.com", "segredo");
        assertMensagem("Não foi possível cadastrar. Verifique os dados.",
                () -> auth.cadastrar("Outra", "MARIA@email.com", "123456"));
        assertMensagem("Preencha todos os campos.", () -> auth.cadastrar("", "a@b.com", "123456"));
        assertMensagem("Informe um e-mail válido.", () -> auth.cadastrar("Ana", "ana-sem-arroba", "123456"));
        assertMensagem("A senha deve ter pelo menos 6 caracteres.", () -> auth.cadastrar("Ana", "ana@b.com", "123"));
    }

    private static DespesaFatura despesa(String descricao, LocalDate data) {
        return new DespesaFatura(descricao, BigDecimal.TEN, BigDecimal.TEN, 1, "Lazer", data);
    }

    private static void assertMensagem(String esperada, Runnable acao) {
        RuntimeException ex = assertThrows(RuntimeException.class, acao::run);
        assertEquals(esperada, ex.getMessage());
    }
}
