# CoreBank - Business Rules

## 1. Objetivo

Definir as regras de negócio que deverão ser respeitadas
durante o desenvolvimento do sistema bancário.

## 2. Cadastro de clientes

- RN001: Todo cliente deverá possuir um nome.
- RN002: Cada cliente deverá possuir um identificador único.
- RN003: Os dados utilizados deverão ser fictícios.

## 3. Contas bancárias

- RN004: Toda conta deverá possuir um titular.
- RN005: O número da conta deverá ser único.
- RN006: O saldo inicial não poderá ser negativo.
- RN007: Uma conta poderá possuir saldo igual a zero.
- RN008: O saldo não poderá ser alterado diretamente
  por operações externas ao domínio bancário.

## 4. Depósitos

- RN009: O valor do depósito deverá ser maior que zero.
- RN010: O depósito deverá aumentar o saldo da conta.
- RN011: Um depósito inválido não poderá alterar o saldo.

## 5. Saques

- RN012: O valor do saque deverá ser maior que zero.
- RN013: O saldo deverá ser suficiente para realizar o saque.
- RN014: O saque deverá diminuir o saldo da conta.
- RN015: Um saque recusado não poderá alterar o saldo.

## 6. Transferências

- RN016: As contas de origem e destino deverão existir.
- RN017: A conta de origem deverá possuir saldo suficiente.
- RN018: O valor da transferência deverá ser positivo.
- RN019: A conta de origem não poderá ser igual à de destino.
- RN020: Uma transferência recusada não poderá alterar
  o saldo de nenhuma das contas.
- RN021: O valor debitado deverá ser igual ao valor creditado.

## 7. Transações e extratos

- RN022: Toda operação bem-sucedida deverá possuir um registro.
- RN023: Cada transação deverá possuir um identificador.
- RN024: Cada transação deverá registrar data, valor e tipo.
- RN025: O extrato deverá apresentar o histórico de operações.

## 8. Segurança e controle

- RN026: Contas bloqueadas não poderão iniciar movimentações.
- RN027: Credenciais não poderão ser publicadas no GitHub.
- RN028: Operações financeiras deverão ser simuladas.
- RN029: Nenhuma operação envolverá dinheiro real.

## 9. Representação monetária

- Inicialmente, os valores serão representados em centavos
  utilizando o tipo long.
- Posteriormente, será utilizado BigDecimal.
- Valores monetários não deverão utilizar float ou double
  na versão definitiva do sistema.

## 10. Implementação incremental

As regras serão implementadas conforme a evolução dos
conhecimentos técnicos adquiridos durante o curso.

A existência de uma regra neste documento não significa
que ela já esteja implementada no sistema.