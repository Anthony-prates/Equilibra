package equilibra.service;

import equilibra.model.Cartao;
import equilibra.model.DespesaFatura;
import equilibra.repository.DespesaRepository;
import equilibra.service.calculo.CalculadoraFatura;
import equilibra.service.validacao.ValidadorDespesa;
import java.math.BigDecimal;
import java.text.Normalizer;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FaturaService {

    private static final Comparator<DespesaFatura> MAIS_RECENTES_PRIMEIRO =
            Comparator.comparing(DespesaFatura::getData).thenComparingInt(DespesaFatura::getId).reversed();

    private final DespesaRepository despesaRepository;
    private final Clock relogio;

    public FaturaService(DespesaRepository despesaRepository) {
        this(despesaRepository, Clock.systemDefaultZone());
    }

    @Autowired
    public FaturaService(DespesaRepository despesaRepository, Clock relogio) {
        this.despesaRepository = despesaRepository;
        this.relogio = relogio;
    }

    public List<DespesaFatura> listarDespesas(Cartao cartao) {
        if (cartao == null) {
            return new ArrayList<>();
        }
        List<DespesaFatura> despesas = new ArrayList<>(despesaRepository.buscarPorCartaoId(cartao.getId()));
        despesas.sort(MAIS_RECENTES_PRIMEIRO);
        return despesas;
    }

    public List<DespesaFatura> buscar(Cartao cartao, String termo) {
        List<DespesaFatura> despesas = listarDespesas(cartao);
        if (termo == null || termo.trim().isEmpty()) {
            return despesas;
        }
        String filtro = normalizar(termo);
        return despesas.stream()
                .filter(d -> normalizar(d.getDescricao()).contains(filtro)
                        || normalizar(d.getCategoria()).contains(filtro))
                .collect(Collectors.toList());
    }

    /** Minúsculas e sem acentos, para a busca achar "alimentacao" em "Alimentação". */
    private static String normalizar(String texto) {
        return Normalizer.normalize(texto.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase();
    }

    public BigDecimal calcularLimiteUtilizado(Cartao cartao) {
        return CalculadoraFatura.somarValores(listarDespesas(cartao));
    }

    public BigDecimal calcularLimiteDisponivel(Cartao cartao) {
        if (cartao == null) {
            return BigDecimal.ZERO;
        }
        return CalculadoraFatura.limiteDisponivel(cartao.getLimite(), calcularLimiteUtilizado(cartao));
    }

    public DespesaFatura obterDespesa(int id) {
        DespesaFatura despesa = despesaRepository.buscarPorId(id);
        if (despesa == null) {
            throw new RecursoNaoEncontradoException("Despesa não encontrada.");
        }
        return despesa;
    }

    public DespesaFatura registrarDespesa(Cartao cartao, String descricao, BigDecimal valor,
                                          String categoria, boolean parcelada, int parcelas) {
        if (cartao == null) {
            throw new IllegalStateException("Nenhum cartão selecionado.");
        }
        int qtdParcelas = ValidadorDespesa.validarEObterParcelas(
                descricao, valor, categoria, parcelada, parcelas);

        DespesaFatura despesa = new DespesaFatura(
                descricao.trim(), valor, CalculadoraFatura.valorParcela(valor, qtdParcelas),
                qtdParcelas, categoria, LocalDate.now(relogio));
        despesaRepository.inserir(cartao.getId(), despesa);
        return despesa;
    }

    public void atualizarDespesa(DespesaFatura despesa, String descricao, BigDecimal valor,
                                 String categoria, boolean parcelada, int parcelas) {
        if (despesa == null) {
            throw new IllegalArgumentException("Despesa inválida.");
        }
        int qtdParcelas = ValidadorDespesa.validarEObterParcelas(
                descricao, valor, categoria, parcelada, parcelas);

        despesa.setDescricao(descricao.trim());
        despesa.setValor(valor);
        despesa.setValorParcela(CalculadoraFatura.valorParcela(valor, qtdParcelas));
        despesa.setParcelas(qtdParcelas);
        despesa.setCategoria(categoria);
        despesaRepository.atualizar(despesa);
    }

    public void removerDespesa(int id) {
        despesaRepository.remover(id);
    }
}
