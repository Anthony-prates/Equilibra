package equilibra.util;

public class MoedaUtil {

    private MoedaUtil() {
    }

    public static String formatar(double valor) {
        return String.format("R$ %,.2f", valor).replace(',', 'X').replace('.', ',').replace('X', '.');
    }
}
