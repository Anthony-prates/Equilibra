# Equilibra - API

API REST do Equilibra, o sistema de controle financeiro pessoal (carteiras, cartões e despesas de fatura). Ela nasceu como aplicação desktop em Java Swing e, no Projeto Integrador, virou um projeto Java Web com Spring Boot. As regras de negócio continuam as mesmas; só a tela saiu daqui.

O front-end fica em outro repositório, o `Equilibra-app` (HTML, CSS e JavaScript), e consome esta API. Para usar o sistema, os dois precisam estar rodando ao mesmo tempo.

---

## Tecnologias

| Tecnologia | Uso |
|---|---|
| Java 21 + Spring Boot 3.5 (Spring MVC) | API REST |
| Spring JDBC (`JdbcTemplate`) | acesso ao banco, nos DAOs |
| MySQL 8.4 (via Docker) | persistência dos dados |
| Maven | build e dependências (abre direto no NetBeans) |
| JUnit 5, MockMvc e H2 | testes automatizados |

## Estrutura

```
sql/                     schema.sql (tabelas) e seed.sql (dados de teste)
docker-compose.yml       MySQL pronto para uso
docs/                    documentos das etapas anteriores e bugtracking
src/main/java/equilibra/
  EquilibraApplication   ponto de partida do Spring Boot
  web/                   camada web: controllers, DTOs, login por token, tratamento de erros, CORS
  service/               regras de negócio (Auth, Carteira, Cartao, Fatura)
    calculo/ validacao/  cálculo de parcela e limite; validação de despesa e cartão
  repository/            interfaces de acesso a dados
  dao/                   implementação JDBC das interfaces
  model/                 Usuario, Carteira, Cartao, DespesaFatura
  util/                  senha (SHA-256 + salt) e moeda
src/test/java/equilibra/ testes (regras, validações e API ponta a ponta)
```

A camada `web` depende de `service`, que depende só das interfaces de `repository`. Os `dao` implementam essas interfaces, por isso as regras de negócio podem ser testadas sem banco.

## Como executar

1. Suba o banco (cria as tabelas e os dados de teste na primeira vez):

   ```
   docker compose up -d
   ```

2. Rode a API:

   ```
   mvn spring-boot:run
   ```

   Ela fica em `http://localhost:8080`. No NetBeans, abra a pasta como projeto Maven e execute `EquilibraApplication`.

3. Rode o front-end (veja o README do `Equilibra-app`) e acesse `http://localhost:8000`.

Usuário de teste: `admin@equilibra.com` / `123456`.

Para zerar o banco e voltar aos dados iniciais: `docker compose down -v && docker compose up -d`.

### Configuração

Tudo tem valor padrão para rodar local. Para mudar, use variáveis de ambiente:

| Variável | Padrão |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/equilibra?...` |
| `DB_USER` / `DB_PASSWORD` | `equilibra` / `equilibra` |
| `PORT` | `8080` |
| `CORS_ORIGENS` | `http://localhost:*,http://127.0.0.1:*` |

## Testes

```
mvn test
```

Os testes não precisam de MySQL: as regras de negócio usam repositórios em memória e os testes da API usam o H2 (banco em memória).

| Tipo | Onde | O que cobre |
|---|---|---|
| Unitários | `util`, `service/calculo`, `service/validacao` | parcela, limite, moeda, validação de despesa e cartão |
| Regras de negócio | `service/RegrasNegocioTest` | limite, ordenação, busca, exclusão em cascata, cadastro e login |
| API | `web/ApiIntegracaoTest` | login por token, validações, acesso a dados de outro usuário e fluxo completo |

## Endpoints

Todas as rotas, menos as duas primeiras, exigem o cabeçalho `Authorization: Bearer <token>`. Os erros voltam como `{"mensagem": "..."}`.

| Método e rota | O que faz |
|---|---|
| `POST /api/auth/login` | entra com nome ou e-mail e senha; devolve o token |
| `POST /api/auth/cadastro` | cria um usuário |
| `GET /api/auth/me`, `POST /api/auth/logout` | usuário logado; encerra a sessão |
| `GET, POST /api/carteiras` | lista e cria carteiras |
| `GET, PUT, DELETE /api/carteiras/{id}` | consulta, renomeia e exclui (com cartões e despesas) |
| `GET, POST /api/carteiras/{id}/cartoes` | lista e cria cartões da carteira |
| `GET, PUT, DELETE /api/cartoes/{id}` | consulta, edita e exclui (com as despesas) |
| `GET, POST /api/cartoes/{id}/despesas` | lista (com `?busca=`) e registra despesas |
| `GET /api/cartoes/{id}/resumo` | limite, utilizado, disponível e percentual |
| `GET, PUT, DELETE /api/despesas/{id}` | consulta, edita e exclui |

Códigos usados: `200`, `201` (criado), `204` (sem corpo), `400` (dado inválido), `401` (sem login ou sessão expirada), `404` (não existe ou é de outro usuário), `500` (erro interno).

O token fica na memória da API: ao reiniciá-la, é preciso entrar de novo.

## Bugtracking

Os defeitos encontrados nos testes e como foram corrigidos estão em `docs/bugtracking.md`.
