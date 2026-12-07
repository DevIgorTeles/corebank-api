# 🏦 CoreBank

![Java](https://img.shields.io/badge/Java-25-orange)
![Status](https://img.shields.io/badge/Status-Em%20desenvolvimento-blue)
![Version](https://img.shields.io/badge/Version-Pre--alpha-lightgrey)

## 📖 Sobre o projeto

O CoreBank é um projeto autoral de um sistema bancário desenvolvido
em Java, com foco em desenvolvimento back-end, regras de negócio,
arquitetura de software e boas práticas de programação.

O projeto é desenvolvido de forma incremental, partindo dos
fundamentos da linguagem Java até a construção de uma API REST
utilizando Spring Boot e MySQL.

Cada etapa do desenvolvimento é documentada e versionada,
permitindo acompanhar a evolução técnica do sistema.

## 🎯 Objetivos

- Consolidar os fundamentos da linguagem Java.
- Aplicar programação orientada a objetos (POO).
- Desenvolver regras de negócio do domínio bancário.
- Implementar operações financeiras consistentes.
- Integrar bancos de dados relacionais.
- Desenvolver uma API REST.
- Aplicar boas práticas de arquitetura e segurança.
- Implementar testes automatizados.
- Utilizar Git e GitHub para versionamento.

## ⚙️ Funcionalidades

### Implementadas

- [x] Estrutura inicial do projeto.
- [x] Configuração do versionamento.
- [x] Ponto de entrada da aplicação.
- [x] Leitura dos dados do titular.
- [x] Leitura do número da conta.
- [x] Leitura do saldo inicial.
- [x] Formatação dos dados bancários.
- [x] Depósito bancário.
- [x] Cálculo do saldo atualizado.

### Planejadas

- [ ] Cadastro de clientes.
- [ ] Abertura de contas bancárias.
- [ ] Consulta de saldo.
- [ ] Depósitos.
- [ ] Saques.
- [ ] Transferências entre contas.
- [ ] Histórico de transações.
- [ ] Extrato bancário.
- [ ] Conta corrente e poupança.
- [ ] Bloqueio e desbloqueio de contas.
- [ ] Simulação de operações Pix.
- [ ] Simulação de empréstimos.
- [ ] Relatórios financeiros.
- [ ] Auditoria e análise de risco.
- [ ] Persistência em banco de dados.
- [ ] Autenticação e autorização.
- [ ] API REST.

## 🛠️ Tecnologias

### Atualmente utilizadas

- Java 25
- IntelliJ IDEA
- Git
- GitHub

### Planejadas

- Maven
- JDBC
- MySQL
- JPA
- Hibernate
- Spring Boot
- Spring Security
- JUnit
- Mockito
- Docker
- GitHub Actions
- Swagger / OpenAPI

## 🗺️ Roadmap

| Versão | Entrega | Status |
|---|---|---|
| v0.1.0 | Estrutura sequencial e cálculo de saldo | 🟡 Em desenvolvimento |
| v0.2.0 | Menu bancário funcional | ⚪ Planejado |
| v0.3.0 | POO, contas e transferências | ⚪ Planejado |
| v0.4.0 | Extrato, estados e exceções | ⚪ Planejado |
| v0.5.0 | Persistência com MySQL | ⚪ Planejado |
| v0.6.0 | API REST com Spring Boot | ⚪ Planejado |
| v1.0.0 | Segurança, testes e CI/CD | ⚪ Planejado |

## 📂 Estrutura do projeto

```text
corebank-api/
├── src/
│   └── br/
│       └── com/
│           └── corebank/
│               └── Main.java
├── .gitignore
└── README.md
```

A estrutura será evoluída conforme a implementação de novas
funcionalidades e a introdução de padrões de arquitetura.

## 🚀 Como executar

### Pré-requisitos

- JDK 25
- Git
- IntelliJ IDEA ou outra IDE compatível com Java

### Clonar o repositório

```bash
git clone https://github.com/DevIgorTeles/corebank-api.git
```

### Acessar o diretório

```bash
cd corebank-api
```

### Executar a aplicação

1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK 25.
3. Marque a pasta `src` como Sources Root, caso necessário.
4. Execute a classe `Main.java`.

## 📌 Versionamento

O projeto utiliza o padrão Conventional Commits para manter
um histórico de desenvolvimento organizado e compreensível.

| Prefixo | Finalidade |
|---|---|
| feat | Nova funcionalidade |
| fix | Correção de erros |
| docs | Documentação |
| chore | Configuração e manutenção |
| refactor | Refatoração de código |
| style | Formatação de código |
| test | Testes |
| build | Compilação e dependências |
| perf | Melhorias de desempenho |
| ci | Integração contínua |

### Exemplo de commit

```bash
git commit -m "feat: implement deposit"
```

## ⚠️ Aviso

Este projeto possui finalidade exclusivamente educacional.
Não realiza operações financeiras reais.
Todos os dados e transações utilizados são fictícios.

## 👨‍💻 Autor

**Igor Teles**

Estudante de Sistemas de Informação | Back-end Java

- [GitHub](https://github.com/DevIgorTeles)
- [LinkedIn](https://www.linkedin.com/in/igor-teles-81a38018b/)