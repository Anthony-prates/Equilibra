package equilibra.web.dto;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.DespesaFatura;
import equilibra.model.Usuario;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Objetos de entrada e saída da API (o que trafega em JSON). */
public final class Dtos {

    private Dtos() {
    }

    public record LoginRequest(String login, String senha) {
    }

    public record CadastroRequest(String nome, String email, String senha) {
    }

    public record UsuarioResponse(int id, String nome, String email) {
        public static UsuarioResponse de(Usuario usuario) {
            return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail());
        }
    }

    public record AuthResponse(String token, UsuarioResponse usuario) {
    }

    public record CarteiraRequest(String nome) {
    }

    public record CarteiraResponse(int id, String nome, int totalCartoes) {
        public static CarteiraResponse de(Carteira carteira, int totalCartoes) {
            return new CarteiraResponse(carteira.getId(), carteira.getNome(), totalCartoes);
        }
    }

    public record CartaoRequest(String nome, String tipo, BigDecimal limite, int vencimentoFatura,
                                int melhorDiaCompra) {
    }

    public record CartaoResponse(int id, int carteiraId, String nome, String tipo, BigDecimal limite,
                                 int vencimentoFatura, int melhorDiaCompra) {
        public static CartaoResponse de(Cartao cartao) {
            return new CartaoResponse(cartao.getId(), cartao.getCarteira().getId(), cartao.getNome(),
                    cartao.getTipo(), cartao.getLimite(), cartao.getVencimentoFatura(), cartao.getMelhorDiaCompra());
        }
    }

    public record DespesaRequest(String descricao, BigDecimal valor, String categoria, boolean parcelada,
                                 int parcelas) {
    }

    public record DespesaResponse(int id, int cartaoId, String descricao, BigDecimal valor,
                                  BigDecimal valorParcela, int parcelas, String categoria, LocalDate data) {
        public static DespesaResponse de(DespesaFatura despesa, int cartaoId) {
            return new DespesaResponse(despesa.getId(), cartaoId, despesa.getDescricao(), despesa.getValor(),
                    despesa.getValorParcela(), despesa.getParcelas(), despesa.getCategoria(), despesa.getData());
        }
    }

    public record ResumoCartaoResponse(BigDecimal limite, BigDecimal utilizado, BigDecimal disponivel,
                                       int percentual) {
    }

    public record ErroResponse(String mensagem) {
    }
}
