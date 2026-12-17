# Equilibra

## Status do projeto

**Em desenvolvimento**

O Equilibra está em evolução contínua no âmbito do Projeto Integrador (PI), com funcionalidades de gestão financeira pessoal já implementadas e integração com banco de dados MySQL.

---

## Tecnologias aplicadas

| Tecnologia | Aplicação no projeto |
|------------|----------------------|
| **Java** | Linguagem principal da aplicação desktop |
| **Java Swing** | Interface gráfica (telas de login, carteiras, cartões e faturas) |
| **MySQL** | Banco de dados relacional para persistência dos dados |
| **JDBC** | Conexão e execução de consultas SQL a partir do Java |
| **SQL** | Modelagem e manipulação das tabelas (`schema.sql`, `seed.sql`) |
| **NetBeans** | Ambiente de desenvolvimento e construção do projeto |
| **POO** | Organização em camadas: model, DAO, service e UI |

---

## Time de desenvolvedores

- Anthony Prates

---

## Objetivo do software

O **Equilibra** é um sistema de controle financeiro pessoal voltado ao gerenciamento de gastos com cartão de crédito. O software permite que o usuário organize suas finanças em **carteiras**, cadastre **cartões** com limite e datas de fatura, e registre **despesas** vinculadas a cada cartão.

O objetivo é oferecer uma visão clara do limite utilizado, do limite disponível e do histórico de despesas, auxiliando o usuário no planejamento e no acompanhamento de seus gastos mensais.

---

## Funcionalidades do sistema

### Autenticação e usuário

- Cadastro de usuário (nome, e-mail e senha)
- Login com nome ou e-mail
- Armazenamento de senha com criptografia (hash SHA-256 + salt)

### Carteiras

- Listar carteiras do usuário logado
- Criar nova carteira
- Editar nome da carteira
- Excluir carteira (com remoção em cascata de cartões e despesas vinculados)
- Navegar para a gestão de cartões

### Cartões

- Listar cartões de uma carteira
- Cadastrar cartão (nome, tipo, limite, vencimento da fatura e melhor dia de compra)
- Editar dados do cartão
- Excluir cartão (com remoção das despesas vinculadas)
- Acessar o histórico financeiro (fatura) do cartão

### Despesas (fatura do cartão)

- Listar despesas do cartão selecionado
- Registrar despesa (descrição, valor, categoria e parcelamento)
- Editar despesa existente
- Excluir despesa
- Buscar despesas por descrição ou categoria
- Exibir resumo de limite total, limite utilizado e limite disponível

### Persistência de dados

- Conexão com banco MySQL via arquivo de configuração (`config/database.properties`)
- Operações CRUD persistidas no banco de dados
- Script de criação das tabelas (`sql/schema.sql`)
- Script de dados iniciais para testes (`sql/seed.sql`)

---

## Estrutura do projeto

```
Equilibra-App/
├── config/          # Configuração de conexão com o banco
├── docs/            # Documento do projeto desktop e relatório da Etapa 6
├── lib/             # Driver JDBC (MySQL Connector)
├── sql/             # Scripts de banco (schema e seed)
├── src/equilibra/
│   ├── config/      # Raiz de composição (Servicos): monta DAOs e serviços
│   ├── dao/         # Implementações JDBC dos repositórios
│   ├── model/       # Entidades (Usuario, Carteira, Cartao, DespesaFatura)
│   ├── repository/  # Interfaces de acesso a dados
│   ├── service/     # Casos de uso (Auth, Carteira, Cartao, Fatura)
│   │   ├── calculo/    # Cálculo de fatura, parcela e limite
│   │   └── validacao/  # Validação de despesa e cartão
│   ├── testes/      # Testes das regras de negócio (executados via main)
│   ├── ui/          # Telas Swing e estado da sessão (SessaoUsuario)
│   └── util/        # Utilitários (conexão, senha, formatação de moeda)
└── nbproject/       # Configurações do NetBeans
```

As camadas `model`, `repository`, `service`, `config` e `util` não dependem do Swing. A interface depende
dos serviços, e os serviços dependem apenas das interfaces de `repository`.

---

## Como executar

1. Crie o banco executando `sql/schema.sql` no MySQL (DBeaver ou cliente similar).
2. Popule dados de teste com `sql/seed.sql` (opcional).
3. Configure `config/database.properties` com URL, usuário e senha do MySQL.
4. Abra o projeto no NetBeans e execute a classe `equilibra.Main`.

### Executar os testes (sem banco de dados)

Os testes das regras de negócio usam repositórios em memória. No NetBeans, informe `--testes` em
*Propriedades do projeto > Executar > Argumentos* e execute `equilibra.Main`, ou, pelo terminal:

```
javac -encoding UTF-8 -d build/classes -cp lib/mysql-connector-java-8.0.21.jar $(find src -name '*.java')
java -cp build/classes:lib/mysql-connector-java-8.0.21.jar equilibra.Main --testes
```

**Usuário de teste (seed):** `admin@equilibra.com` / `123456`
