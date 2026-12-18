package equilibra.web;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.service.CartaoService;
import equilibra.service.CarteiraService;
import equilibra.web.auth.AuthInterceptor;
import equilibra.web.dto.Dtos.CartaoRequest;
import equilibra.web.dto.Dtos.CartaoResponse;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
public class CartaoController {

    private final CartaoService cartaoService;
    private final CarteiraService carteiraService;

    public CartaoController(CartaoService cartaoService, CarteiraService carteiraService) {
        this.cartaoService = cartaoService;
        this.carteiraService = carteiraService;
    }

    @GetMapping("/api/carteiras/{carteiraId}/cartoes")
    public List<CartaoResponse> listar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                       @PathVariable int carteiraId) {
        Carteira carteira = carteiraService.obter(usuario, carteiraId);
        return cartaoService.listarDaCarteira(carteira).stream().map(CartaoResponse::de).toList();
    }

    @PostMapping("/api/carteiras/{carteiraId}/cartoes")
    @ResponseStatus(HttpStatus.CREATED)
    public CartaoResponse criar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                @PathVariable int carteiraId, @RequestBody CartaoRequest pedido) {
        Carteira carteira = carteiraService.obter(usuario, carteiraId);
        Cartao cartao = cartaoService.criar(carteira, pedido.nome(), pedido.tipo(), Dinheiro.normalizar(pedido.limite()),
                pedido.vencimentoFatura(), pedido.melhorDiaCompra());
        return CartaoResponse.de(cartao);
    }

    @GetMapping("/api/cartoes/{id}")
    public CartaoResponse obter(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                @PathVariable int id) {
        return CartaoResponse.de(cartaoService.obter(usuario, id));
    }

    @PutMapping("/api/cartoes/{id}")
    public CartaoResponse atualizar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                    @PathVariable int id, @RequestBody CartaoRequest pedido) {
        Cartao cartao = cartaoService.obter(usuario, id);
        cartao.setNome(pedido.nome());
        cartao.setTipo(pedido.tipo());
        cartao.setLimite(Dinheiro.normalizar(pedido.limite()));
        cartao.setVencimentoFatura(pedido.vencimentoFatura());
        cartao.setMelhorDiaCompra(pedido.melhorDiaCompra());
        cartaoService.atualizar(cartao);
        return CartaoResponse.de(cartao);
    }

    @DeleteMapping("/api/cartoes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario, @PathVariable int id) {
        cartaoService.remover(cartaoService.obter(usuario, id).getId());
    }
}
