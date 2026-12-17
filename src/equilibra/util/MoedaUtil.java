package equilibra.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public final class MoedaUtil {

    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    private MoedaUtil() {
    }

    public static String formatar(BigDecimal valor) {
        DecimalFormat formato = new DecimalFormat("#,##0.00", new DecimalFormatSymbols(LOCALE_BR));
        return "R$ " + formato.format(valor);
    }

    public static String formatarParaCampo(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP).toPlainString().replace('.', ',');
    }

    public static BigDecimal converter(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new NumberFormatException("Valor vazio.");
        }
        String normalizado = texto.trim().replace(".", "").replace(",", ".");
        return new BigDecimal(normalizado).setScale(2, RoundingMode.HALF_UP);
    }
}
