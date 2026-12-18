package equilibra.service.validacao;

import java.math.BigDecimal;

public final class ValidadorCartao {

    private static final java.util.Set<String> TIPOS = java.util.Set.of("Crédito", "Débito");

    private ValidadorCartao() {
    }

    public static void validar(String nome, String tipo, BigDecimal limite, int vencimentoFatura, int melhorDiaCompra) {
        validar(nome, tipo, limite);
        if (!diaValido(vencimentoFatura)) {
            throw new IllegalArgumentException("O vencimento da fatura deve ser um dia entre 1 e 31.");
        }
        if (!diaValido(melhorDiaCompra)) {
            throw new IllegalArgumentException("O melhor dia de compra deve ser um dia entre 1 e 31.");
        }
    }

    private static boolean diaValido(int dia) {
        return dia >= 1 && dia <= 31;
    }

    public static void validar(String nome, String tipo, BigDecimal limite) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do cartão.");
        }
        if (Limites.excede(nome, Limites.NOME)) {
            throw new IllegalArgumentException("O nome do cartão deve ter no máximo 100 caracteres.");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o tipo do cartão.");
        }
        if (!TIPOS.contains(tipo.trim())) {
            throw new IllegalArgumentException("Tipo de cartão inválido. Use Crédito ou Débito.");
        }
        if (limite == null || limite.signum() <= 0) {
            throw new IllegalArgumentException("Limite deve ser maior que zero.");
        }
        if (Limites.excede(limite)) {
            throw new IllegalArgumentException("Limite muito alto. O máximo é R$ 9.999.999.999,99.");
        }
    }
}
