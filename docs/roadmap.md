# CoreBank - Development Roadmap

## Objetivo

Documentar a evolução técnica do CoreBank, desde os
fundamentos da linguagem Java até uma API REST bancária,
aplicando boas práticas de desenvolvimento de software.

---

## Fase 01 - Fundamentos de Java

### v0.1.0 - Estrutura inicial
Seções 1 a 4

- [x] Criar repositório GitHub.
- [x] Configurar ambiente Java.
- [x] Configurar .gitignore.
- [x] Criar estrutura inicial do projeto.
- [x] Implementar classe Main.
- [x] Documentar o projeto no README.
- [x] Criar roadmap de desenvolvimento.
- [ ] Documentar algoritmos bancários.
- [ ] Documentar regras de negócio.
- [ ] Receber dados do titular.
- [ ] Receber número da conta.
- [ ] Receber saldo inicial.
- [ ] Implementar depósito.
- [ ] Exibir saldo atualizado.

### v0.2.0 - Menu bancário
Seções 5 a 7

- [ ] Implementar estruturas condicionais.
- [ ] Validar valores das operações.
- [ ] Implementar saque.
- [ ] Validar saldo insuficiente.
- [ ] Implementar consulta de saldo.
- [ ] Criar menu interativo.
- [ ] Utilizar estruturas repetitivas.
- [ ] Implementar simulação de parcelas.
- [ ] Organizar operações em métodos.

---

## Fase 02 - Programação Orientada a Objetos

### v0.3.0 - Domínio bancário
Seções 8 a 10

- [ ] Criar entidade Customer.
- [ ] Criar entidade Account.
- [ ] Implementar construtores.
- [ ] Aplicar encapsulamento.
- [ ] Utilizar BigDecimal.
- [ ] Gerenciar múltiplas contas.
- [ ] Consultar contas por identificador.
- [ ] Implementar transferências internas.

### v0.4.0 - Regras bancárias
Seções 11 a 14

- [ ] Registrar data de abertura de contas.
- [ ] Registrar data e hora das transações.
- [ ] Criar entidade Transaction.
- [ ] Implementar enums.
- [ ] Implementar histórico de operações.
- [ ] Implementar extrato bancário.
- [ ] Implementar bloqueio de contas.
- [ ] Criar conta corrente.
- [ ] Criar conta poupança.
- [ ] Aplicar herança e polimorfismo.
- [ ] Implementar tratamento de exceções.

---

## Fase 03 - Java Avançado e Banco de Dados

### v0.5.0 - Persistência de dados
Seções 15 a 19

- [ ] Manipular arquivos.
- [ ] Exportar extratos em CSV.
- [ ] Implementar interfaces.
- [ ] Criar contratos de repositórios.
- [ ] Utilizar Generics, Set e Map.
- [ ] Cadastrar chaves Pix fictícias.
- [ ] Implementar transferências Pix simuladas.
- [ ] Utilizar Stream API e lambdas.
- [ ] Gerar relatórios financeiros.
- [ ] Implementar alertas de risco.
- [ ] Modelar banco de dados relacional.
- [ ] Integrar MySQL com JDBC.
- [ ] Implementar transações atômicas.

---

## Fase 04 - Desenvolvimento Back-end

### v0.6.0 - API REST
Seções 20 a 22

- [ ] Aprofundar conhecimentos em Git.
- [ ] Trabalhar com branches e Pull Requests.
- [ ] Migrar projeto para Maven.
- [ ] Implementar JPA e Hibernate.
- [ ] Configurar Spring Boot.
- [ ] Organizar arquitetura em camadas.
- [ ] Implementar Controllers.
- [ ] Implementar Services.
- [ ] Implementar Repositories.
- [ ] Implementar DTOs.
- [ ] Criar endpoints REST.
- [ ] Implementar validação de requisições.
- [ ] Documentar endpoints.
- [ ] Validar operações utilizando Postman.

### Etapas complementares
Seções 23 a 26

- [ ] Revisar arquitetura e regras de negócio.
- [ ] Documentar diagramas de domínio.
- [ ] Avaliar MongoDB para eventos de auditoria.
- [ ] Avaliar cliente desktop opcional.
- [ ] Revisar documentação e dependências.

---

## Fase 05 - Evolução profissional

### v1.0.0 - Versão estável
Após a conclusão do curso

- [ ] Implementar testes unitários com JUnit.
- [ ] Implementar testes com Mockito.
- [ ] Implementar testes de integração.
- [ ] Gerenciar migrações com Flyway.
- [ ] Implementar Spring Security.
- [ ] Implementar autenticação e autorização.
- [ ] Proteger endpoints.
- [ ] Implementar idempotência em transferências.
- [ ] Implementar simulação de empréstimos.
- [ ] Implementar auditoria financeira.
- [ ] Implementar análise de risco.
- [ ] Configurar Docker.
- [ ] Configurar GitHub Actions.
- [ ] Documentar API com OpenAPI.
- [ ] Publicar primeira versão estável.

---

## Status atual

- Versão: v0.1.0 (aguardando publicação)
- Fase: Fundamentos de Java
- Seção concluída: 04 - Estrutura sequencial
- Próxima seção: 05 - Estrutura condicional
- Próxima versão: v0.2.0

## Considerações

O desenvolvimento será incremental, respeitando a evolução
dos conhecimentos técnicos e priorizando código legível,
regras de negócio consistentes e boas práticas de engenharia
de software.

As funcionalidades financeiras são exclusivamente simuladas,
com finalidade educacional.