package equilibra.testes;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.DespesaFatura;
import equilibra.model.Usuario;
import equilibra.service.AuthService;
import equilibra.service.CartaoService;
import equilibra.service.CarteiraService;
import equilibra.service.FaturaService;
import equilibra.service.calculo.CalculadoraFatura;
import equilibra.util.MoedaUtil;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

/**
 * Testes das regras de negócio executados a partir de main(), sem banco de dados.
 * Execução: java -cp build/classes equilibra.Main --testes
 */
public class TestesRegrasNegocio {

    private static int aprovados;
    private static int reprovados;

    public static void main(String[] args) {
        System.exit(executar() ? 0 : 1);
    }

    public static boolean executar() {
        aprovados = 0;
        reprovados = 0;

        testarCalculoDeParcela();
        testarLimiteUtilizadoEDisponivel();
        testarValidacaoDeDespesa();
        testarValidacaoDeCartao();
        testarOrdenacaoPorData();
        testarBuscaPorTermo();
        testarExclusaoEmCascata();
        testarConversaoDeMoeda();
        testarCadastroELogin();

        System.out.println();
        System.out.println("Resultado: " + aprovados + " aprovados, " + reprovados + " reprovados");
        return reprovados == 0;
    }

    private static void testarCalculoDeParcela() {
        System.out.println("# Cálculo de parcela");
        verificarIgual("1000 em 3x", new BigDecimal("333.33"), CalculadoraFatura.valorParcela(new BigDecimal("1000"), 3));
        verificarIgual("100 em 1x", new BigDecimal("100.00"), CalculadoraFatura.valorParcela(new BigDecimal("100"), 1));
        verificarIgual("arredonda para cima", new BigDecimal("0.67"), CalculadoraFatura.valorParcela(new BigDecimal("2"), 3));
        verificarExcecao("parcelas zero", "Quantidade de parcelas inválida.",
                () -> CalculadoraFatura.valorParcela(BigDecimal.TEN, 0));
    }

    private static void testarLimiteUtilizadoEDisponivel() {
        System.out.println("# Limite utilizado e disponível");
        Cenario c = new Cenario();
        verificarIgual("sem despesas", BigDecimal.ZERO, c.fatura.calcularLimiteUtilizado(c.cartao));

        c.fatura.registrarDespesa(c.cartao, "Mercado", new BigDecimal("250.50"), "Alimentação", false, 1);
        c.fatura.registrarDespesa(c.cartao, "Notebook", new BigDecimal("1000.00"), "Eletrônicos", true, 3);

        verificarIgual("utilizado", new BigDecimal("1250.50"), c.fatura.calcularLimiteUtilizado(c.cartao));
        verificarIgual("disponível", new BigDecimal("3749.50"), c.fatura.calcularLimiteDisponivel(c.cartao));
        verificarIgual("cartão nulo", BigDecimal.ZERO, c.fatura.calcularLimiteDisponivel(null));
    }

    private static void testarValidacaoDeDespesa() {
        System.out.println("# Validação de despesa");
        Cenario c = new Cenario();
        verificarExcecao("descrição vazia", "Preencha a descrição.",
                () -> c.fatura.registrarDespesa(c.cartao, " ", BigDecimal.TEN, "Lazer", false, 1));
        verificarExcecao("valor zero", "Valor deve ser maior que zero.",
                () -> c.fatura.registrarDespesa(c.cartao, "Cinema", BigDecimal.ZERO, "Lazer", false, 1));
        verificarExcecao("sem categoria", "Selecione uma categoria.",
                () -> c.fatura.registrarDespesa(c.cartao, "Cinema", BigDecimal.TEN, "", false, 1));
        verificarExcecao("parcelas inválidas", "Quantidade de parcelas inválida.",
                () -> c.fatura.registrarDespesa(c.cartao, "Cinema", BigDecimal.TEN, "Lazer", true, 0));

        DespesaFatura avista = c.fatura.registrarDespesa(c.cartao, "Cinema", BigDecimal.TEN, "Lazer", false, 5);
        verificarIgual("não parcelada ignora parcelas", 1, avista.getParcelas());
    }

    private static void testarValidacaoDeCartao() {
        System.out.println("# Validação de cartão");
        Cenario c = new Cenario();
        verificarExcecao("nome vazio", "Informe o nome do cartão.",
                () -> c.cartaoService.criar(c.carteira, "", "Crédito", BigDecimal.TEN, 10, 3));
        verificarExcecao("limite zero", "Limite deve ser maior que zero.",
                () -> c.cartaoService.criar(c.carteira, "Nubank", "Crédito", BigDecimal.ZERO, 10, 3));
        verificarExcecao("sem carteira", "Nenhuma carteira selecionada.",
                () -> c.cartaoService.criar(null, "Nubank", "Crédito", BigDecimal.TEN, 10, 3));
    }

    private static void testarOrdenacaoPorData() {
        System.out.println("# Ordenação por data (mais recente primeiro)");
        Cenario c = new Cenario();
        c.despesas.inserir(c.cartao.getId(), despesa("Janeiro", LocalDate.of(2026, 1, 20)));
        c.despesas.inserir(c.cartao.getId(), despesa("Dezembro 2025", LocalDate.of(2025, 12, 5)));
        c.despesas.inserir(c.cartao.getId(), despesa("Fevereiro", LocalDate.of(2026, 2, 1)));

        List<DespesaFatura> lista = c.fatura.listarDespesas(c.cartao);
        verificarIgual("primeira", "Fevereiro", lista.get(0).getDescricao());
        verificarIgual("segunda", "Janeiro", lista.get(1).getDescricao());
        verificarIgual("terceira", "Dezembro 2025", lista.get(2).getDescricao());
    }

    private static void testarBuscaPorTermo() {
        System.out.println("# Busca por termo");
        Cenario c = new Cenario();
        c.fatura.registrarDespesa(c.cartao, "Mercado Central", BigDecimal.TEN, "Alimentação", false, 1);
        c.fatura.registrarDespesa(c.cartao, "Cinema", BigDecimal.TEN, "Lazer", false, 1);

        verificarIgual("por descrição", 1, c.fatura.buscar(c.cartao, "mercado").size());
        verificarIgual("por categoria", 1, c.fatura.buscar(c.cartao, "LAZER").size());
        verificarIgual("termo vazio devolve tudo", 2, c.fatura.buscar(c.cartao, "  ").size());
    }

    private static void testarExclusaoEmCascata() {
        System.out.println("# Exclusão em cascata");
        Cenario c = new Cenario();
        c.fatura.registrarDespesa(c.cartao, "Mercado", BigDecimal.TEN, "Alimentação", false, 1);
        c.fatura.registrarDespesa(c.cartao, "Cinema", BigDecimal.TEN, "Lazer", false, 1);
        Cartao outro = c.cartaoService.criar(c.carteira, "Itaú", "Débito", new BigDecimal("500"), 5, 1);
        c.fatura.registrarDespesa(outro, "Padaria", BigDecimal.ONE, "Alimentação", false, 1);

        c.cartaoService.remover(c.cartao.getId());
        verificarIgual("remover cartão apaga as despesas dele", 1, c.despesas.total());
        verificarIgual("remover cartão mantém os outros", 1, c.cartoes.total());

        c.carteiraService.remover(c.carteira.getId());
        verificarIgual("remover carteira apaga cartões", 0, c.cartoes.total());
        verificarIgual("remover carteira apaga despesas", 0, c.despesas.total());
        verificarIgual("remover carteira apaga a carteira", 0, c.carteiras.total());
    }

    private static void testarConversaoDeMoeda() {
        System.out.println("# Conversão de moeda");
        verificarIgual("converter com milhar", new BigDecimal("1500.50"), MoedaUtil.converter("1.500,50"));
        verificarIgual("converter simples", new BigDecimal("10.00"), MoedaUtil.converter("10"));
        verificarIgual("formatar", "R$ 1.234,50", MoedaUtil.formatar(new BigDecimal("1234.5")));
        verificarIgual("campo de edição", "1500,00", MoedaUtil.formatarParaCampo(new BigDecimal("1500")));

        BigDecimal original = new BigDecimal("1500.00");
        BigDecimal aposEdicao = MoedaUtil.converter(MoedaUtil.formatarParaCampo(original));
        verificarIgual("editar sem alterar não corrompe o valor", original, aposEdicao);

        verificarExcecao("texto inválido", null, () -> MoedaUtil.converter("abc"));
    }

    private static void testarCadastroELogin() {
        System.out.println("# Cadastro e login");
        RepositoriosEmMemoria.Usuarios repo = new RepositoriosEmMemoria.Usuarios();
        AuthService auth = new AuthService(repo);

        Usuario novo = auth.cadastrar("Maria", "maria@email.com", "segredo");
        verificarIgual("cadastro devolve usuário com id", true, novo.getId() > 0);
        verificarIgual("senha não vaza no retorno", null, novo.getSenha());
        verificarIgual("senha guardada com hash", true,
                !"segredo".equals(repo.buscarPorLogin("maria@email.com").getSenha()));

        verificarIgual("login por e-mail", true, auth.login("maria@email.com", "segredo") != null);
        verificarIgual("login por nome", true, auth.login("maria", "segredo") != null);
        verificarIgual("senha errada", null, auth.login("maria@email.com", "errada"));
        verificarIgual("usuário inexistente", null, auth.login("ninguem", "segredo"));
        verificarIgual("campos vazios", null, auth.login("", ""));

        verificarExcecao("e-mail duplicado", "Não foi possível cadastrar. Verifique os dados.",
                () -> auth.cadastrar("Outra", "MARIA@email.com", "123"));
        verificarExcecao("campos obrigatórios", "Preencha todos os campos.",
                () -> auth.cadastrar("", "a@b.com", "123"));
    }

    private static DespesaFatura despesa(String descricao, LocalDate data) {
        return new DespesaFatura(descricao, BigDecimal.TEN, BigDecimal.TEN, 1, "Outros", data);
    }

    private static void verificarIgual(String nome, Object esperado, Object obtido) {
        boolean ok = esperado == null ? obtido == null : esperado.equals(obtido);
        registrar(ok, nome, ok ? "" : " (esperado " + esperado + ", obtido " + obtido + ")");
    }

    private static void verificarExcecao(String nome, String mensagemEsperada, Runnable acao) {
        try {
            acao.run();
            registrar(false, nome, " (nenhuma exceção lançada)");
        } catch (RuntimeException e) {
            boolean ok = mensagemEsperada == null || mensagemEsperada.equals(e.getMessage());
            registrar(ok, nome, ok ? "" : " (mensagem: " + e.getMessage() + ")");
        }
    }

    private static void registrar(boolean ok, String nome, String detalhe) {
        if (ok) {
            aprovados++;
        } else {
            reprovados++;
        }
        System.out.println("  [" + (ok ? "OK" : "FALHOU") + "] " + nome + detalhe);
    }

    /** Monta o mesmo grafo de objetos do Servicos, mas com repositórios em memória. */
    private static class Cenario {
        final RepositoriosEmMemoria.Carteiras carteiras = new RepositoriosEmMemoria.Carteiras();
        final RepositoriosEmMemoria.Cartoes cartoes = new RepositoriosEmMemoria.Cartoes();
        final RepositoriosEmMemoria.Despesas despesas = new RepositoriosEmMemoria.Despesas();
        final Clock relogio = Clock.fixed(
                LocalDate.of(2026, 3, 10).atStartOfDay(ZoneId.of("America/Sao_Paulo")).toInstant(),
                ZoneId.of("America/Sao_Paulo"));
        final FaturaService fatura = new FaturaService(despesas, relogio);
        final CartaoService cartaoService = new CartaoService(cartoes, despesas);
        final CarteiraService carteiraService = new CarteiraService(carteiras, cartoes, cartaoService);
        final Carteira carteira;
        final Cartao cartao;

        Cenario() {
            Usuario usuario = new Usuario("Teste", "teste@email.com", "x");
            usuario.setId(1);
            carteira = carteiraService.criar(usuario, "Pessoal");
            cartao = cartaoService.criar(carteira, "Nubank", "Crédito", new BigDecimal("5000"), 10, 3);
        }
    }
}
