package equilibra.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

public class MoedaUtilTest {

    @Test
    public void formatarUsaPadraoBrasileiro() {
        assertEquals("R$ 1.234,50", MoedaUtil.formatar(new BigDecimal("1234.5")));
    }

    @Test
    public void converterAceitaSeparadorDeMilhar() {
        assertEquals(new BigDecimal("1500.50"), MoedaUtil.converter("1.500,50"));
    }

    @Test
    public void editarSemAlterarNaoCorrompeOValor() {
        BigDecimal original = new BigDecimal("1500.00");
        String campo = MoedaUtil.formatarParaCampo(original);
        assertEquals("1500,00", campo);
        assertEquals(original, MoedaUtil.converter(campo));
    }
}
