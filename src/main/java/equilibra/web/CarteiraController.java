package equilibra.web;

import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.service.CartaoService;
import equilibra.service.CarteiraService;
import equilibra.web.auth.AuthInterceptor;
import equilibra.web.dto.Dtos.CarteiraRequest;
import equilibra.web.dto.Dtos.CarteiraResponse;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/carteiras")
public class CarteiraController {

    private final CarteiraService carteiraService;
    private final CartaoService cartaoService;

    public CarteiraController(CarteiraService carteiraService, CartaoService cartaoService) {
        this.carteiraService = carteiraService;
        this.cartaoService = cartaoService;
    }

    @GetMapping
    public List<CarteiraResponse> listar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario) {
        return carteiraService.listarDoUsuario(usuario).stream()
                .map(c -> CarteiraResponse.de(c, cartaoService.listarDaCarteira(c).size()))
                .toList();
    }

    @GetMapping("/{id}")
    public CarteiraResponse obter(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                  @PathVariable int id) {
        Carteira carteira = carteiraService.obter(usuario, id);
        return CarteiraResponse.de(carteira, cartaoService.listarDaCarteira(carteira).size());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarteiraResponse criar(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                  @RequestBody CarteiraRequest pedido) {
        return CarteiraResponse.de(carteiraService.criar(usuario, pedido.nome()), 0);
    }

    @PutMapping("/{id}")
    public CarteiraResponse renomear(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario,
                                     @PathVariable int id, @RequestBody CarteiraRequest pedido) {
        Carteira carteira = carteiraService.obter(usuario, id);
        carteira.setNome(pedido.nome());
        carteiraService.atualizar(carteira);
        return CarteiraResponse.de(carteira, cartaoService.listarDaCarteira(carteira).size());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@RequestAttribute(AuthInterceptor.ATRIBUTO_USUARIO) Usuario usuario, @PathVariable int id) {
        carteiraService.remover(carteiraService.obter(usuario, id).getId());
    }
}
