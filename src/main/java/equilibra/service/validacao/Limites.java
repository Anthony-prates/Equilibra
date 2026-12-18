package equilibra.service.validacao;

import java.math.BigDecimal;

/** Tamanhos máximos aceitos, iguais aos das colunas do banco (sql/schema.sql). */
public final class Limites {

    public static final int NOME = 100;
    public static final int EMAIL = 150;
    public static final int DESCRICAO = 255;
    public static final int CATEGORIA = 50;
    public static final int MAX_PARCELAS = 99;
    public static final BigDecimal VALOR_MAXIMO = new BigDecimal("9999999999.99");

    private Limites() {
    }

    public static boolean excede(String texto, int maximo) {
        return texto != null && texto.trim().length() > maximo;
    }

    public static boolean excede(BigDecimal valor) {
        return valor != null && valor.compareTo(VALOR_MAXIMO) > 0;
    }
}
