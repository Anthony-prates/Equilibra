package equilibra.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MoedaUtil {

    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    private MoedaUtil() {
    }

    public static String formatar(double valor) {
        DecimalFormat formato = new DecimalFormat("#,##0.00", new DecimalFormatSymbols(LOCALE_BR));
        return "R$ " + formato.format(valor);
    }

    public static String formatarParaCampo(double valor) {
        return String.format(LOCALE_BR, "%.2f", valor);
    }

    public static double converter(String texto) {
        return Double.parseDouble(texto.trim().replace(".", "").replace(",", "."));
    }
}
