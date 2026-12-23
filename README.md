# Transações Bancárias com Exceções Personalizadas

Atividade de Programação Orientada a Objetos II (POO II) em Java: simulação de transferências entre contas bancárias usando exceções verificadas personalizadas para tratar erros.

## O que foi implementado

- `Conta`: número da conta, saldo, indicação de cliente especial e limite de cheque especial (o limite só vale para clientes especiais). O método `debita` lança `SIException` quando o valor excede o saldo disponível (saldo + limite).
- `Banco`: mantém a lista de contas e oferece:
  - `transferencia(origem, destino, valor)`: lança `CNEException` se a conta de origem ou de destino não existir e propaga `SIException` em caso de saldo insuficiente.
  - `balanco()`: imprime todas as contas, o total em saldos positivos e o total de limite utilizado (saldos negativos).
- `CNEException` (conta inexistente) e `SIException` (saldo insuficiente): exceções personalizadas que estendem `Exception`.
- `TestaBanco`: cria três contas (uma comum e duas especiais), executa dez transferências com casos válidos e inválidos, trata as exceções com `try/catch/finally` e imprime o balanço antes e depois.

## Tecnologias

- Java 22 (definido no `pom.xml`)
- Maven

## Estrutura

```
src/main/java/org/example/
├── Banco.java
├── Conta.java
├── CNEException.java
├── SIException.java
└── TestaBanco.java      # ponto de entrada
```

## Como executar

Com JDK 22 ou superior, na raiz do repositório:

```bash
javac -d out src/main/java/org/example/*.java
java -cp out org.example.TestaBanco
```

Ou abra o projeto como projeto Maven no IntelliJ IDEA e execute a classe `org.example.TestaBanco`.

## Autor

Aquiles Ascar
