package equilibra.service.validacao;

import java.math.BigDecimal;

public final class ValidadorDespesa {

    private ValidadorDespesa() {
    }

    public static int validarEObterParcelas(String descricao, BigDecimal valor, String categoria,
                                            boolean parcelada, int parcelas) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Preencha a descrição.");
        }
        if (Limites.excede(descricao, Limites.DESCRICAO)) {
            throw new IllegalArgumentException("A descrição deve ter no máximo 255 caracteres.");
        }
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero.");
        }
        if (Limites.excede(valor)) {
            throw new IllegalArgumentException("Valor muito alto. O máximo é R$ 9.999.999.999,99.");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecione uma categoria.");
        }
        if (Limites.excede(categoria, Limites.CATEGORIA)) {
            throw new IllegalArgumentException("A categoria deve ter no máximo 50 caracteres.");
        }
        if (!parcelada) {
            return 1;
        }
        if (parcelas <= 0 || parcelas > Limites.MAX_PARCELAS) {
            throw new IllegalArgumentException("Quantidade de parcelas inválida.");
        }
        return parcelas;
    }
}
