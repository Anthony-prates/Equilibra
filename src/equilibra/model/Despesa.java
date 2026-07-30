package equilibra.model;

import java.time.LocalDate;

public class Despesa {

    private int id;
    private String descricao;
    private double valor;
    private LocalDate vencimento;
    private String status;
    private Usuario usuario;
    private Categoria categoria;

    public Despesa() {
    }

    public Despesa(String descricao, double valor, LocalDate vencimento, String status,
                   Usuario usuario, Categoria categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.vencimento = vencimento;
        this.status = status;
        this.usuario = usuario;
        this.categoria = categoria;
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

    public LocalDate getVencimento() {
        return vencimento;
    }

    public void setVencimento(LocalDate vencimento) {
        this.vencimento = vencimento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
