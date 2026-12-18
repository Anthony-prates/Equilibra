package equilibra.service.validacao;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

public class ValidadorCartaoTest {

    @Test
    public void cartaoCompletoEhValido() {
        assertDoesNotThrow(() -> ValidadorCartao.validar("Nubank", "Crédito", new BigDecimal("5000"), 10, 3));
    }

    @Test
    public void vencimentoForaDoMesLancaErro() {
        assertEquals("O vencimento da fatura deve ser um dia entre 1 e 31.",
                erro("Nubank", "Crédito", BigDecimal.TEN, 0, 3));
        assertEquals("O vencimento da fatura deve ser um dia entre 1 e 31.",
                erro("Nubank", "Crédito", BigDecimal.TEN, 32, 3));
    }

    @Test
    public void melhorDiaForaDoMesLancaErro() {
        assertEquals("O melhor dia de compra deve ser um dia entre 1 e 31.",
                erro("Nubank", "Crédito", BigDecimal.TEN, 10, 40));
    }

    @Test
    public void nomeTipoELimiteContinuamObrigatorios() {
        assertEquals("Informe o nome do cartão.", erro(" ", "Crédito", BigDecimal.TEN, 10, 3));
        assertEquals("Informe o tipo do cartão.", erro("Nubank", "", BigDecimal.TEN, 10, 3));
        assertEquals("Limite deve ser maior que zero.", erro("Nubank", "Crédito", BigDecimal.ZERO, 10, 3));
    }

    @Test
    public void tipoDeveSerCreditoOuDebito() {
        assertEquals("Tipo de cartão inválido. Use Crédito ou Débito.",
                erro("Nubank", "Qualquer", BigDecimal.TEN, 10, 3));
    }

    @Test
    public void nomeELimiteAcimaDoTamanhoDaColunaLancamErro() {
        assertEquals("O nome do cartão deve ter no máximo 100 caracteres.",
                erro("a".repeat(101), "Crédito", BigDecimal.TEN, 10, 3));
        assertEquals("Limite muito alto. O máximo é R$ 9.999.999.999,99.",
                erro("Nubank", "Crédito", new BigDecimal("10000000000"), 10, 3));
    }

    private static String erro(String nome, String tipo, BigDecimal limite, int vencimento, int melhorDia) {
        return assertThrows(IllegalArgumentException.class,
                () -> ValidadorCartao.validar(nome, tipo, limite, vencimento, melhorDia)).getMessage();
    }
}
