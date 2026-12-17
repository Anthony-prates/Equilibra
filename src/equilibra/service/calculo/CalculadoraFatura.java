package equilibra.service.calculo;

import equilibra.model.DespesaFatura;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public final class CalculadoraFatura {

    private CalculadoraFatura() {
    }

    public static BigDecimal somarValores(List<DespesaFatura> despesas) {
        BigDecimal total = BigDecimal.ZERO;
        for (DespesaFatura despesa : despesas) {
            total = total.add(despesa.getValor());
        }
        return total;
    }

    public static BigDecimal limiteDisponivel(BigDecimal limite, BigDecimal utilizado) {
        return limite.subtract(utilizado);
    }

    public static BigDecimal valorParcela(BigDecimal valor, int parcelas) {
        if (parcelas <= 0) {
            throw new IllegalArgumentException("Quantidade de parcelas inválida.");
        }
        return valor.divide(BigDecimal.valueOf(parcelas), 2, RoundingMode.HALF_UP);
    }
}
