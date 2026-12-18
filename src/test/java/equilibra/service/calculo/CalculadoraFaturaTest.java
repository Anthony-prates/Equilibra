package equilibra.service.calculo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import equilibra.model.DespesaFatura;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;

public class CalculadoraFaturaTest {

    @Test
    public void valorParcelaDivideEArredondaParaCima() {
        assertEquals(new BigDecimal("333.33"), CalculadoraFatura.valorParcela(new BigDecimal("1000"), 3));
        assertEquals(new BigDecimal("0.67"), CalculadoraFatura.valorParcela(new BigDecimal("2"), 3));
    }

    @Test
    public void valorParcelaDeUmaParcelaEhOProprioValor() {
        assertEquals(new BigDecimal("100.00"), CalculadoraFatura.valorParcela(new BigDecimal("100"), 1));
    }

    @Test
    public void valorParcelaRejeitaZeroParcelas() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraFatura.valorParcela(BigDecimal.TEN, 0));
    }

    @Test
    public void somarValoresSomaOTotalDasDespesas() {
        DespesaFatura mercado = despesa("250.50");
        DespesaFatura notebook = despesa("1000.00");
        assertEquals(new BigDecimal("1250.50"), CalculadoraFatura.somarValores(Arrays.asList(mercado, notebook)));
    }

    @Test
    public void somarValoresSemDespesasEhZero() {
        assertEquals(BigDecimal.ZERO, CalculadoraFatura.somarValores(Collections.<DespesaFatura>emptyList()));
    }

    @Test
    public void limiteDisponivelEhLimiteMenosUtilizado() {
        assertEquals(new BigDecimal("3749.50"),
                CalculadoraFatura.limiteDisponivel(new BigDecimal("5000"), new BigDecimal("1250.50")));
    }

    private static DespesaFatura despesa(String valor) {
        BigDecimal v = new BigDecimal(valor);
        return new DespesaFatura("teste", v, v, 1, "Compra", LocalDate.of(2026, 1, 1));
    }
}
