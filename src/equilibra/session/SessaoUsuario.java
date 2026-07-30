package equilibra.session;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.Usuario;

public class SessaoUsuario {

    private static Usuario usuarioLogado;
    private static Carteira carteiraSelecionada;
    private static Cartao cartaoSelecionado;

    private SessaoUsuario() {
    }

    public static void iniciarSessao(Usuario usuario) {
        usuarioLogado = usuario;
    }

    public static void encerrarSessao() {
        usuarioLogado = null;
        carteiraSelecionada = null;
        cartaoSelecionado = null;
    }

    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public static Carteira getCarteiraSelecionada() {
        return carteiraSelecionada;
    }

    public static void setCarteiraSelecionada(Carteira carteira) {
        carteiraSelecionada = carteira;
    }

    public static Cartao getCartaoSelecionado() {
        return cartaoSelecionado;
    }

    public static void setCartaoSelecionado(Cartao cartao) {
        cartaoSelecionado = cartao;
    }
}
