package equilibra.model.dto;

import equilibra.util.MoedaUtil;

public class DespesaFatura {

    private int id;
    private String descricao;
    private double valor;
    private double valorParcela;
    private int parcelas;
    private String categoria;
    private String data;

    public DespesaFatura() {
    }

    public DespesaFatura(String descricao, double valor, double valorParcela, int parcelas,
                         String categoria, String data) {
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double getValorParcela() {
        return valorParcela;
    }

    public void setValorParcela(double valorParcela) {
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

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getValorFormatado() {
        return MoedaUtil.formatar(valor);
    }

    public String getValorParcelaFormatado() {
        return MoedaUtil.formatar(valorParcela);
    }
}
