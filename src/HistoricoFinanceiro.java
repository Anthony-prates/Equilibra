import java.time.LocalDate;

public class HistoricoFinanceiro {

    private int id;
    private LocalDate data;
    private String descricao;
    private double valor;
    private Usuario usuario;

    public HistoricoFinanceiro() {
    }

    public HistoricoFinanceiro(LocalDate data, String descricao, double valor, Usuario usuario) {
        this.data = data;
        this.descricao = descricao;
        this.valor = valor;
        this.usuario = usuario;
    }

    public boolean registrar() {
        return false;
    }

    public boolean listar() {
        return false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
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

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
