package equilibra.model;

import equilibra.util.MoedaUtil;

public class Cartao {

    private int id;
    private String nome;
    private String tipo;
    private double limite;
    private int vencimentoFatura;
    private int melhorDiaCompra;
    private Carteira carteira;

    public Cartao() {
    }

    public Cartao(String nome, String tipo, double limite, Carteira carteira) {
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

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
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

    public String getLimiteFormatado() {
        return MoedaUtil.formatar(limite);
    }
}
