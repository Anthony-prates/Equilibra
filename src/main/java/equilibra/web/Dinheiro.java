package equilibra.web;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Padroniza valores em reais com duas casas, como o banco guarda. */
final class Dinheiro {

    private Dinheiro() {
    }

    static BigDecimal normalizar(BigDecimal valor) {
        return valor == null ? null : valor.setScale(2, RoundingMode.HALF_UP);
    }
}
