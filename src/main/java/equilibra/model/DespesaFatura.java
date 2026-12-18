package equilibra.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class DespesaFatura {

    private int id;
    private int cartaoId;
    private String descricao;
    private BigDecimal valor = BigDecimal.ZERO;
    private BigDecimal valorParcela = BigDecimal.ZERO;
    private int parcelas = 1;
    private String categoria;
    private LocalDate data;

    public DespesaFatura() {
    }

    public DespesaFatura(String descricao, BigDecimal valor, BigDecimal valorParcela, int parcelas,
                         String categoria, LocalDate data) {
        this.descricao = descricao;
        this.valor = valor;
        this.valorParcela = valorParcela;
        this.parcelas = parcelas;
        this.categoria = categoria;
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCartaoId() {
        return cartaoId;
    }

    public void setCartaoId(int cartaoId) {
        this.cartaoId = cartaoId;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public BigDecimal getValorParcela() {
        return valorParcela;
    }

    public void setValorParcela(BigDecimal valorParcela) {
        this.valorParcela = valorParcela;
    }

    public int getParcelas() {
        return parcelas;
    }

    public void setParcelas(int parcelas) {
        this.parcelas = parcelas;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}
