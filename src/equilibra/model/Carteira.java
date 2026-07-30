package equilibra.model;

public class Carteira {

    private int id;
    private String nome;
    private double saldo;
    private Usuario usuario;

    public Carteira() {
    }

    public Carteira(String nome, double saldo, Usuario usuario) {
        this.nome = nome;
        this.saldo = saldo;
        this.usuario = usuario;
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

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
