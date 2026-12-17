package equilibra.service.calculo;

import equilibra.model.dto.DespesaFatura;
import java.util.List;

public final class CalculadoraFatura {

    private CalculadoraFatura() {
    }

    public static double somarValores(List<DespesaFatura> despesas) {
        double total = 0;
        for (DespesaFatura despesa : despesas) {
            total += despesa.getValor();
        }
        return total;
    }

    public static double limiteDisponivel(double limite, double utilizado) {
        return limite - utilizado;
    }

    public static double valorParcela(double valor, int parcelas) {
        if (parcelas <= 0) {
            throw new IllegalArgumentException("Quantidade de parcelas inválida.");
        }
        return valor / parcelas;
    }
}
