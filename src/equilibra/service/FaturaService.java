package equilibra.service;

import equilibra.dao.DespesaDAO;
import equilibra.model.Cartao;
import equilibra.model.dto.DespesaFatura;
import equilibra.service.calculo.CalculadoraFatura;
import equilibra.service.validacao.ValidadorDespesa;
import equilibra.util.MoedaUtil;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class FaturaService {

    private final DespesaDAO despesaDAO = new DespesaDAO();

    public List<DespesaFatura> listarDespesas(Cartao cartao) {
        return despesaDAO.buscarPorCartao(cartao);
    }

    public List<DespesaFatura> buscar(Cartao cartao, String termo) {
        List<DespesaFatura> despesas = listarDespesas(cartao);
        if (termo == null || termo.trim().isEmpty()) {
            return despesas;
        }
        String filtro = termo.trim().toLowerCase();
        return despesas.stream()
                .filter(d -> d.getDescricao().toLowerCase().contains(filtro)
                        || d.getCategoria().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
    }

    public double calcularLimiteUtilizado(Cartao cartao) {
        return CalculadoraFatura.somarValores(listarDespesas(cartao));
    }

    public double calcularLimiteDisponivel(Cartao cartao) {
        if (cartao == null) {
            return 0;
        }
        return CalculadoraFatura.limiteDisponivel(cartao.getLimite(), calcularLimiteUtilizado(cartao));
    }

    public String formatarLimite(Cartao cartao) {
        return cartao != null ? cartao.getLimiteFormatado() : MoedaUtil.formatar(0);
    }

    public DespesaFatura registrarDespesa(Cartao cartao, String descricao, double valor,
                                          String categoria, boolean parcelada, int parcelas) {
        if (cartao == null) {
            throw new IllegalStateException("Nenhum cartão selecionado.");
        }
        int qtdParcelas = ValidadorDespesa.validarEObterParcelas(
                descricao, valor, categoria, parcelada, parcelas);

        double valorParcela = CalculadoraFatura.valorParcela(valor, qtdParcelas);
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        DespesaFatura despesa = new DespesaFatura(
                descricao.trim(), valor, valorParcela, qtdParcelas, categoria, data);
        despesaDAO.inserir(cartao, despesa);
        return despesa;
    }

    public void atualizarDespesa(DespesaFatura despesa, String descricao, double valor,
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
        despesaDAO.atualizar(despesa);
    }

    public void removerDespesa(int id) {
        despesaDAO.remover(id);
    }
}
