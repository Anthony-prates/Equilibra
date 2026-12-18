package equilibra.web;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Testes da API ponta a ponta (controllers, services e DAOs) com banco H2 em memória. */
@SpringBootTest
@AutoConfigureMockMvc
public class ApiIntegracaoTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper json;

    private String token;

    @BeforeEach
    public void cadastrarELogar() throws Exception {
        String email = UUID.randomUUID() + "@teste.com";
        enviar(post("/api/auth/cadastro"), null,
                "{\"nome\":\"" + email + "\",\"email\":\"" + email + "\",\"senha\":\"segredo\"}")
                .andExpect(status().isCreated());
        JsonNode login = corpo(enviar(post("/api/auth/login"), null,
                "{\"login\":\"" + email + "\",\"senha\":\"segredo\"}").andExpect(status().isOk()));
        token = login.get("token").asText();
    }

    @Test
    public void rotasProtegidasExigemToken() throws Exception {
        mvc.perform(get("/api/carteiras")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/carteiras").header("Authorization", "Bearer invalido"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void loginComSenhaErradaRetorna401() throws Exception {
        enviar(post("/api/auth/login"), null, "{\"login\":\"ninguem\",\"senha\":\"x\"}")
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.mensagem", is("Usuário ou senha inválidos.")));
    }

    @Test
    public void logoutInvalidaOToken() throws Exception {
        mvc.perform(post("/api/auth/logout").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
        mvc.perform(get("/api/auth/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void cadastroValidaEmailESenha() throws Exception {
        enviar(post("/api/auth/cadastro"), null, "{\"nome\":\"Ana\",\"email\":\"sem-arroba\",\"senha\":\"123456\"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", is("Informe um e-mail válido.")));
        enviar(post("/api/auth/cadastro"), null, "{\"nome\":\"Ana\",\"email\":\"ana@x.com\",\"senha\":\"123\"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", is("A senha deve ter pelo menos 6 caracteres.")));
    }

    @Test
    public void fluxoCompletoCarteiraCartaoEDespesa() throws Exception {
        int carteira = criarCarteira("Pessoal");
        mvc.perform(get("/api/carteiras").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].totalCartoes", is(0)));

        int cartao = criarCartao(carteira);
        enviar(post("/api/cartoes/" + cartao + "/despesas"), token,
                "{\"descricao\":\"Notebook\",\"valor\":1000,\"categoria\":\"Compra\",\"parcelada\":true,\"parcelas\":3}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.valorParcela", is(333.33)))
                .andExpect(jsonPath("$.parcelas", is(3)));
        enviar(post("/api/cartoes/" + cartao + "/despesas"), token,
                "{\"descricao\":\"Mercado\",\"valor\":250.5,\"categoria\":\"Alimentação\",\"parcelada\":false,\"parcelas\":1}")
                .andExpect(status().isCreated());

        mvc.perform(get("/api/cartoes/" + cartao + "/resumo").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.utilizado", is(1250.5)))
                .andExpect(jsonPath("$.disponivel", is(3749.5)))
                .andExpect(jsonPath("$.percentual", is(25)));

        mvc.perform(get("/api/cartoes/" + cartao + "/despesas").param("busca", "merc")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].descricao", is("Mercado")));
    }

    @Test
    public void despesaInvalidaRetorna400ComMensagem() throws Exception {
        int cartao = criarCartao(criarCarteira("Pessoal"));
        enviar(post("/api/cartoes/" + cartao + "/despesas"), token,
                "{\"descricao\":\"\",\"valor\":10,\"categoria\":\"Lazer\",\"parcelada\":false,\"parcelas\":1}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", is("Preencha a descrição.")));
        enviar(post("/api/cartoes/" + cartao + "/despesas"), token,
                "{\"descricao\":\"Cinema\",\"valor\":0,\"categoria\":\"Lazer\",\"parcelada\":false,\"parcelas\":1}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", is("Valor deve ser maior que zero.")));
    }

    @Test
    public void cartaoComDiaInvalidoRetorna400() throws Exception {
        int carteira = criarCarteira("Pessoal");
        enviar(post("/api/carteiras/" + carteira + "/cartoes"), token,
                "{\"nome\":\"Nubank\",\"tipo\":\"Crédito\",\"limite\":100,\"vencimentoFatura\":40,\"melhorDiaCompra\":3}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", is("O vencimento da fatura deve ser um dia entre 1 e 31.")));
    }

    @Test
    public void outroUsuarioNaoEnxergaOsDadosDeQuemCriou() throws Exception {
        int cartao = criarCartao(criarCarteira("Pessoal"));
        String dono = token;
        cadastrarELogar();
        mvc.perform(get("/api/cartoes/" + cartao + "/resumo").header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensagem", is("Cartão não encontrado.")));
        mvc.perform(get("/api/cartoes/" + cartao + "/resumo").header("Authorization", "Bearer " + dono))
                .andExpect(status().isOk());
    }

    @Test
    public void editarEExcluirDespesaECartao() throws Exception {
        int carteira = criarCarteira("Pessoal");
        int cartao = criarCartao(carteira);
        JsonNode despesa = corpo(enviar(post("/api/cartoes/" + cartao + "/despesas"), token,
                "{\"descricao\":\"Cinema\",\"valor\":40,\"categoria\":\"Lazer\",\"parcelada\":false,\"parcelas\":1}")
                .andExpect(status().isCreated()));
        int id = despesa.get("id").asInt();

        enviar(put("/api/despesas/" + id), token,
                "{\"descricao\":\"Teatro\",\"valor\":60,\"categoria\":\"Lazer\",\"parcelada\":false,\"parcelas\":1}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.descricao", is("Teatro")))
                .andExpect(jsonPath("$.valor", is(60.0)));

        mvc.perform(delete("/api/despesas/" + id).header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
        mvc.perform(get("/api/despesas/" + id).header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());

        mvc.perform(delete("/api/cartoes/" + cartao).header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
        mvc.perform(get("/api/carteiras/" + carteira + "/cartoes").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    public void idQueNaoEhNumeroRetorna400() throws Exception {
        mvc.perform(get("/api/cartoes/abc").header("Authorization", "Bearer " + token))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", is("Identificador inválido.")));
    }

    @Test
    public void valoresMaioresQueAColunaRetornam400() throws Exception {
        int cartao = criarCartao(criarCarteira("Pessoal"));
        enviar(post("/api/cartoes/" + cartao + "/despesas"), token,
                "{\"descricao\":\"x\",\"valor\":99999999999999,\"categoria\":\"Compra\",\"parcelada\":false,\"parcelas\":1}")
                .andExpect(status().isBadRequest());
        enviar(post("/api/carteiras"), token, "{\"nome\":\"" + "a".repeat(150) + "\"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", is("O nome da carteira deve ter no máximo 100 caracteres.")));
    }

    private int criarCarteira(String nome) throws Exception {
        return corpo(enviar(post("/api/carteiras"), token, "{\"nome\":\"" + nome + "\"}")
                .andExpect(status().isCreated())).get("id").asInt();
    }

    private int criarCartao(int carteira) throws Exception {
        return corpo(enviar(post("/api/carteiras/" + carteira + "/cartoes"), token,
                "{\"nome\":\"Nubank\",\"tipo\":\"Crédito\",\"limite\":5000,\"vencimentoFatura\":10,\"melhorDiaCompra\":3}")
                .andExpect(status().isCreated())).get("id").asInt();
    }

    private org.springframework.test.web.servlet.ResultActions enviar(
            org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder req, String tokenUsado,
            String corpo) throws Exception {
        req.contentType(MediaType.APPLICATION_JSON).content(corpo);
        if (tokenUsado != null) {
            req.header("Authorization", "Bearer " + tokenUsado);
        }
        return mvc.perform(req);
    }

    private JsonNode corpo(org.springframework.test.web.servlet.ResultActions r) throws Exception {
        return json.readTree(r.andReturn().getResponse().getContentAsString());
    }
}
