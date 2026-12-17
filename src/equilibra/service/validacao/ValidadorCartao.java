package equilibra.service.validacao;

import java.math.BigDecimal;

public final class ValidadorCartao {

    private ValidadorCartao() {
    }

    public static void validar(String nome, String tipo, BigDecimal limite) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do cartão.");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o tipo do cartão.");
        }
        if (limite == null || limite.signum() <= 0) {
            throw new IllegalArgumentException("Limite deve ser maior que zero.");
        }
    }
}
