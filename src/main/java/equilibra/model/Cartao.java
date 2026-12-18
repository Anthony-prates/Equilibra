package equilibra.model;

import java.math.BigDecimal;

public class Cartao {

    private int id;
    private String nome;
    private String tipo;
    private BigDecimal limite = BigDecimal.ZERO;
    private int vencimentoFatura;
    private int melhorDiaCompra;
    private Carteira carteira;

    public Cartao() {
    }

    public Cartao(String nome, String tipo, BigDecimal limite, Carteira carteira) {
        this.nome = nome;
        this.tipo = tipo;
        this.limite = limite;
        this.carteira = carteira;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getLimite() {
        return limite;
    }

    public void setLimite(BigDecimal limite) {
        this.limite = limite;
    }

    public Carteira getCarteira() {
        return carteira;
    }

    public void setCarteira(Carteira carteira) {
        this.carteira = carteira;
    }

    public int getVencimentoFatura() {
        return vencimentoFatura;
    }

    public void setVencimentoFatura(int vencimentoFatura) {
        this.vencimentoFatura = vencimentoFatura;
    }

    public int getMelhorDiaCompra() {
        return melhorDiaCompra;
    }

    public void setMelhorDiaCompra(int melhorDiaCompra) {
        this.melhorDiaCompra = melhorDiaCompra;
    }
}
