# Bugtracking - Equilibra (Etapa 9)

Defeitos encontrados ao rodar o plano de testes da Etapa 7 sobre o sistema web (front-end + API + MySQL) e ao testar casos de borda da API. Cada registro tem o passo a passo para reproduzir, o resultado obtido, o esperado e a correção.

| ID | Título | Gravidade | Onde | Status |
|---|---|---|---|---|
| BUG-01 | Acentos do seed gravados errado no MySQL | Média | `sql/seed.sql` | Corrigido |
| BUG-02 | Compra parcelada gravada com 1 parcela | Alta | integração front e API | Corrigido |
| BUG-03 | Erro 500 para valor ou texto maior que a coluna | Média | validações da API | Corrigido |
| BUG-04 | Erro 500 quando o id da URL não é número | Baixa | tratamento de erros | Corrigido |
| BUG-05 | Parcelas absurdas aceitas (2 bilhões) | Média | `ValidadorDespesa` | Corrigido |
| BUG-06 | Tipo de cartão aceita qualquer texto | Baixa | `ValidadorCartao` | Corrigido |
| BUG-07 | Busca não ignora acentos | Baixa | `FaturaService.buscar` | Corrigido |

---

## BUG-01 - Acentos do seed gravados errado no MySQL

- **Como foi encontrado:** teste de integração com a API rodando sobre o MySQL do Docker (`GET /api/carteiras/1/cartoes`).
- **Passos:** `docker compose up -d` em um volume novo; chamar a lista de cartões do usuário `admin`.
- **Obtido:** `"tipo":"CrÃ©dito"`. No banco, `HEX(tipo)` = `4372C383C2A96469746F` (UTF-8 gravado duas vezes).
- **Esperado:** `"tipo":"Crédito"` (`4372C3A96469746F`).
- **Causa:** o cliente `mysql` que o Docker usa para carregar os scripts lê o arquivo como latin1.
- **Correção:** `SET NAMES utf8mb4;` na primeira linha de `sql/seed.sql`.
- **Verificação:** banco recriado (`docker compose down -v && up -d`); `HEX(tipo)` = `4372C3A96469746F`.

## BUG-02 - Compra parcelada gravada com 1 parcela

- **Como foi encontrado:** na integração do front-end com a API, ao conferir o que a tela envia contra o que a API espera; depois reproduzido chamando a API direto.
- **Passos:** `POST /api/cartoes/2/despesas` com `{"descricao":"Sem flag","valor":300,"categoria":"Compra","parcelas":3}` (a tela envia só `parcelas`).
- **Obtido:** `201` com `"parcelas":1` e `"valorParcela":300.00`. As parcelas informadas foram descartadas sem aviso.
- **Esperado:** 3 parcelas de R$ 100,00 (CT01, CT07 e CT08 do plano).
- **Causa:** a regra herdada do desktop só considera as parcelas quando `parcelada` é verdadeiro, e a tela não enviava esse campo.
- **Correção:** `src/services/despesas.service.js` (Equilibra-app) passa a enviar `parcelada: parcelas > 1`.
- **Verificação:** na tela, despesa "Notebook" de R$ 1.000,00 em 3 parcelas aparece como `3x` e parcela de R$ 333,33.

## BUG-03 - Erro 500 para valor ou texto maior que a coluna

- **Como foi encontrado:** teste de borda na API (`curl`).
- **Passos:**
  1. `POST /api/cartoes/2/despesas` com `valor` 99999999999999.
  2. O mesmo com `descricao` de 300 caracteres.
  3. `POST /api/carteiras` com `nome` de 150 caracteres.
- **Obtido:** `500` `{"mensagem":"Erro interno. Tente novamente."}` nos três casos (o banco recusa o dado).
- **Esperado:** `400` com mensagem que explique o problema.
- **Correção:** nova classe `Limites` com os tamanhos das colunas; `ValidadorDespesa`, `ValidadorCartao`, `CarteiraService` e `AuthService` passam a validar (ex.: "A descrição deve ter no máximo 255 caracteres."). As mesmas regras foram espelhadas nos validadores do front.
- **Verificação:** os três casos retornam `400`; testes `ValidadorDespesaTest`, `ValidadorCartaoTest` e `ApiIntegracaoTest.valoresMaioresQueAColunaRetornam400`.

## BUG-04 - Erro 500 quando o id da URL não é número

- **Como foi encontrado:** teste de borda na API.
- **Passos:** `GET /api/cartoes/abc` com token válido.
- **Obtido:** `500` `Erro interno. Tente novamente.`
- **Esperado:** `400` `Identificador inválido.`
- **Correção:** `ApiExceptionHandler` trata `MethodArgumentTypeMismatchException`.
- **Verificação:** `400` `Identificador inválido.`; teste `ApiIntegracaoTest.idQueNaoEhNumeroRetorna400`.

## BUG-05 - Parcelas absurdas aceitas

- **Como foi encontrado:** teste de borda na API.
- **Passos:** `POST /api/cartoes/2/despesas` com `valor` 10, `parcelada` verdadeiro e `parcelas` 2000000000.
- **Obtido:** `201`, `"parcelas":2000000000` e `"valorParcela":0.00`.
- **Esperado:** `400` `Quantidade de parcelas inválida.`
- **Correção:** `ValidadorDespesa` aceita de 1 a 99 parcelas; o validador do front também.
- **Verificação:** `400` `Quantidade de parcelas inválida.`; teste `ValidadorDespesaTest.descricaoValorEParcelasAcimaDoLimiteLancamErro`.

## BUG-06 - Tipo de cartão aceita qualquer texto

- **Como foi encontrado:** teste de borda na API.
- **Passos:** `POST /api/carteiras/2/cartoes` com `"tipo":"Qualquer"`.
- **Obtido:** `201`, cartão criado com tipo "Qualquer". A tela só oferece Crédito e Débito.
- **Esperado:** `400`.
- **Correção:** `ValidadorCartao` aceita só `Crédito` e `Débito` ("Tipo de cartão inválido. Use Crédito ou Débito.").
- **Verificação:** `400` com a mensagem; teste `ValidadorCartaoTest.tipoDeveSerCreditoOuDebito`.

## BUG-07 - Busca não ignora acentos

- **Como foi encontrado:** ao comparar o comportamento da busca do front (Etapa 8) com a busca da API depois da integração (relacionado ao CT20).
- **Passos:** em um cartão com a despesa "Mercado" (categoria "Alimentação"), `GET /api/cartoes/2/despesas?busca=alimentacao`.
- **Obtido:** lista vazia `[]`. Com `busca=ALIMENTA` a despesa aparece.
- **Esperado:** a despesa aparece nos dois casos, como já acontecia com os dados simulados do front.
- **Correção:** `FaturaService.buscar` passa a comparar os textos em minúsculas e sem acentos.
- **Verificação:** `busca=alimentacao` devolve a despesa; teste `RegrasNegocioTest.buscaPorDescricaoOuCategoriaIgnoraMaiusculas` ganhou o caso.
