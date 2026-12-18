package equilibra.web;

import equilibra.model.Cartao;
import equilibra.model.DespesaFatura;
import equilibra.model.Usuario;
import equilibra.service.CartaoService;
import equilibra.service.FaturaService;
import equilibra.service.RecursoNaoEncontradoException;
import equilibra.web.auth.AuthInterceptor;
import equilibra.web.dto.Dtos.DespesaRequest;
import equilibra.web.dto.Dtos.DespesaResponse;
import equilibra.web.dto.Dtos.ResumoCartaoResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DespesaController {

    private final FaturaService faturaService;
    private final CartaoService cartaoService;

    public DespesaController(FaturaService faturaService, CartaoService cartaoService) {
        this.faturaService = faturaService;
        this.cartaoService = cartaoService;
    }

    @GetMapping("/api/cartoes/{cartaoId}/despesas")
    public List<DespesaResponse> listar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                        @PathVariable int cartaoId,
                                        @RequestParam(required = false) String busca) {
        Cartao cartao = cartaoService.obter(usuario, cartaoId);
        return faturaService.buscar(cartao, busca).stream()
                .map(d -> DespesaResponse.de(d, cartao.getId()))
                .toList();
    }

    @PostMapping("/api/cartoes/{cartaoId}/despesas")
    @ResponseStatus(HttpStatus.CREATED)
    public DespesaResponse criar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                 @PathVariable int cartaoId, @RequestBody DespesaRequest pedido) {
        Cartao cartao = cartaoService.obter(usuario, cartaoId);
        DespesaFatura despesa = faturaService.registrarDespesa(cartao, pedido.descricao(),
                Dinheiro.normalizar(pedido.valor()), pedido.categoria(), pedido.parcelada(), pedido.parcelas());
        return DespesaResponse.de(despesa, cartao.getId());
    }

    @GetMapping("/api/cartoes/{cartaoId}/resumo")
    public ResumoCartaoResponse resumo(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                       @PathVariable int cartaoId) {
        Cartao cartao = cartaoService.obter(usuario, cartaoId);
        BigDecimal utilizado = faturaService.calcularLimiteUtilizado(cartao);
        BigDecimal disponivel = faturaService.calcularLimiteDisponivel(cartao);
        int percentual = utilizado.multiply(BigDecimal.valueOf(100))
                .divide(cartao.getLimite(), 0, RoundingMode.HALF_UP).min(BigDecimal.valueOf(100)).intValue();
        return new ResumoCartaoResponse(cartao.getLimite(), utilizado, disponivel, percentual);
    }

    @GetMapping("/api/despesas/{id}")
    public DespesaResponse obter(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                 @PathVariable int id) {
        DespesaFatura despesa = despesaDoUsuario(usuario, id);
        return DespesaResponse.de(despesa, despesa.getCartaoId());
    }

    @PutMapping("/api/despesas/{id}")
    public DespesaResponse atualizar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                     @PathVariable int id, @RequestBody DespesaRequest pedido) {
        DespesaFatura despesa = despesaDoUsuario(usuario, id);
        faturaService.atualizarDespesa(despesa, pedido.descricao(), Dinheiro.normalizar(pedido.valor()),
                pedido.categoria(), pedido.parcelada(), pedido.parcelas());
        return DespesaResponse.de(despesa, despesa.getCartaoId());
    }

    @DeleteMapping("/api/despesas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario, @PathVariable int id) {
        faturaService.removerDespesa(despesaDoUsuario(usuario, id).getId());
    }

    /** Só devolve a despesa se o cartão dela for de uma carteira do usuário logado. */
    private DespesaFatura despesaDoUsuario(Usuario usuario, int id) {
        DespesaFatura despesa = faturaService.obterDespesa(id);
        try {
            cartaoService.obter(usuario, despesa.getCartaoId());
        } catch (RecursoNaoEncontradoException ex) {
            throw new RecursoNaoEncontradoException("Despesa não encontrada.");
        }
        return despesa;
    }
}
