package equilibra.service.validacao;

public final class ValidadorCartao {

    private ValidadorCartao() {
    }

    public static void validar(String nome, String tipo, double limite) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do cartão.");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o tipo do cartão.");
        }
        if (limite <= 0) {
            throw new IllegalArgumentException("Limite deve ser maior que zero.");
        }
    }
}
