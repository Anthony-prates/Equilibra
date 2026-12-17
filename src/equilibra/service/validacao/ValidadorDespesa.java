package equilibra.service.validacao;

public final class ValidadorDespesa {

    private ValidadorDespesa() {
    }

    public static int validarEObterParcelas(String descricao, double valor, String categoria,
                                            boolean parcelada, int parcelas) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha a descrição.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero.");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecione uma categoria.");
        }
        if (!parcelada) {
            return 1;
        }
        if (parcelas <= 0) {
            throw new IllegalArgumentException("Quantidade de parcelas inválida.");
        }
        return parcelas;
    }
}
