# CoreBank - Banking Algorithms

## 1. Objetivo

Documentar a lógica das principais operações bancárias
antes da implementação em Java.

## 2. Cadastro inicial da conta

### Entrada

- Nome do titular.
- Número da conta.
- Saldo inicial.

### Processamento

- Receber os dados informados pelo usuário.
- Armazenar os dados em variáveis.

### Saída

- Exibir os dados da conta bancária.

### Pseudocódigo

```text
INÍCIO
    LER nomeTitular
    LER numeroConta
    LER saldoInicial

    EXIBIR nomeTitular
    EXIBIR numeroConta
    EXIBIR saldoInicial
FIM
```

## 3. Depósito bancário

### Objetivo

Adicionar um determinado valor ao saldo da conta.

### Pseudocódigo

```text
INÍCIO
    LER saldoAtual
    LER valorDeposito

    saldoAtual = saldoAtual + valorDeposito

    EXIBIR saldoAtual
FIM
```

### Exemplo

| Informação | Valor |
|---|---:|
| Saldo inicial | R$ 1.000,00 |
| Depósito | R$ 500,00 |
| Saldo final | R$ 1.500,00 |

## 4. Saque bancário

### Objetivo

Retirar um valor da conta quando houver saldo suficiente.

### Pseudocódigo

```text
INÍCIO
    LER valorSaque

    SE valorSaque <= 0 ENTÃO
        EXIBIR "Valor inválido"
    SENÃO SE valorSaque > saldoAtual ENTÃO
        EXIBIR "Saldo insuficiente"
    SENÃO
        saldoAtual = saldoAtual - valorSaque
        EXIBIR saldoAtual
    FIM SE
FIM
```

## 5. Transferência bancária

### Objetivo

Transferir determinado valor entre duas contas bancárias.

### Pseudocódigo

```text
INÍCIO
    LER contaOrigem
    LER contaDestino
    LER valorTransferencia

    SE contas inválidas OU contas iguais ENTÃO
        EXIBIR "Contas inválidas"
    SENÃO SE valorTransferencia <= 0 ENTÃO
        EXIBIR "Valor inválido"
    SENÃO SE valorTransferencia > saldoOrigem ENTÃO
        EXIBIR "Saldo insuficiente"
    SENÃO
        saldoOrigem = saldoOrigem - valorTransferencia
        saldoDestino = saldoDestino + valorTransferencia

        EXIBIR "Transferência realizada"
    FIM SE
FIM
```

## 6. Fluxo de processamento

Todas as operações seguem quatro etapas:

1. Entrada de dados.
2. Validação dos dados.
3. Processamento da operação.
4. Apresentação do resultado.

## 7. Planejamento de implementação

| Operação | Seção | Status |
|---|---|---|
| Entrada de dados | 04 | Planejado |
| Cálculo de depósito | 04 | Planejado |
| Validação de valores | 05 | Planejado |
| Saque bancário | 05 | Planejado |
| Menu interativo | 06 | Planejado |
| Transferência | 10 | Planejado |

Os valores monetários serão inicialmente representados
em centavos, utilizando o tipo long.

Posteriormente, será utilizado BigDecimal para operações
monetárias.

Todos os algoritmos possuem finalidade educacional.