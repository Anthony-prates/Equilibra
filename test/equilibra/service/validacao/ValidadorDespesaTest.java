package equilibra.service.validacao;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import org.junit.Test;

public class ValidadorDespesaTest {

    @Test
    public void despesaNaoParceladaTemUmaParcela() {
        int parcelas = ValidadorDespesa.validarEObterParcelas(
                "Cinema", BigDecimal.TEN, "Lazer", false, 5);
        assertEquals(1, parcelas);
    }

    @Test
    public void despesaParceladaMantemAQuantidadeInformada() {
        int parcelas = ValidadorDespesa.validarEObterParcelas(
                "Notebook", new BigDecimal("3000"), "Compra", true, 10);
        assertEquals(10, parcelas);
    }

    @Test
    public void descricaoVaziaLancaErro() {
        verificarErro("Preencha a descrição.", " ", BigDecimal.TEN, "Lazer", false, 1);
    }

    @Test
    public void valorZeroLancaErro() {
        verificarErro("Valor deve ser maior que zero.", "Cinema", BigDecimal.ZERO, "Lazer", false, 1);
    }

    @Test
    public void parcelasInvalidasLancamErroQuandoParcelada() {
        verificarErro("Quantidade de parcelas inválida.", "Cinema", BigDecimal.TEN, "Lazer", true, 0);
    }

    private static void verificarErro(String mensagem, String descricao, BigDecimal valor,
                                      String categoria, boolean parcelada, int parcelas) {
        try {
            ValidadorDespesa.validarEObterParcelas(descricao, valor, categoria, parcelada, parcelas);
            throw new AssertionError("Era esperada uma IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals(mensagem, e.getMessage());
        }
    }
}
