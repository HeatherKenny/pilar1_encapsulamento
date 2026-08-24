# Pilar 1 - Encapsulamento

Exercício sobre o pilar de **Encapsulamento** da Programação Orientada a Objetos, implementando uma conta bancária simples em Java.

## Sobre

O projeto demonstra encapsulamento através de:

- Atributo `saldo` privado, sem acesso direto de fora da classe
- Métodos públicos (`depositar`, `sacar`) que validam os dados antes de alterar o estado interno
- Apenas um método de leitura (`getSaldo`), sem `setSaldo`, para proteger a integridade dos dados
- Exceção customizada (`SaldoInsuficienteException`) para tratar regras de negócio específicas

## Estrutura

```
Main.java                       # Main para testar ContaBancaria
ContaBancaria.java              # Classe principal com a lógica da conta
SaldoInsuficienteException.java # Exceção lançada em saques com saldo insuficiente
```

## Funcionalidades

| Método | Descrição |
|---|---|
| `depositar(double valor)` | Adiciona valor ao saldo (valor deve ser positivo) |
| `sacar(double valor)` | Remove valor do saldo (valor deve ser positivo e não pode exceder o saldo) |
| `getSaldo()` | Retorna o saldo atual |

## Como executar

```bash
javac ContaBancaria.java SaldoInsuficienteException.java
```

## Tecnologias

- Java 
