# Trabalho de Implementação 01 - POO

Análise e Desenvolvimento de Sistemas - IFTO

Sistema de gestão de contas de energia de imóveis de um condomínio.

## 1) Diagrama de classes UML

```mermaid
classDiagram
    class ContaEnergia {
        -String mes
        -int leituraAnterior
        -int leituraAtual
        +ContaEnergia(String mes, int leituraAnterior, int leituraAtual)
        +getMes() String
        +setMes(String mes) void
        +getLeituraAnterior() int
        +getLeituraAtual() int
        +consumo() int
        +calcularValor() double
        +maisCara(ContaEnergia outra) ContaEnergia
        +resumo() String
    }

    class Imovel {
        -int codigo
        -String proprietario
        -ContaEnergia[] contas
        -int qtd
        +Imovel(int codigo, String proprietario)
        +getCodigo() int
        +setCodigo(int codigo) void
        +getProprietario() String
        +setProprietario(String proprietario) void
        +addConta(ContaEnergia conta) void
        +media() double
        +contaMaisCara() ContaEnergia
        +relatorioAcimaDaMedia() void
        +relatorioAnual() void
        +toString() String
    }

    class App {
        +main(String[] args)$ void
    }

    Imovel "1" o-- "0..12" ContaEnergia : possui
    App ..> Imovel : usa
    App ..> ContaEnergia : usa
```

## 2) Métodos pedidos

| Item | Método |
|------|--------|
| a) Valor a ser pago de uma conta | `ContaEnergia.calcularValor()` |
| b) Relatório das contas acima da média | `Imovel.relatorioAcimaDaMedia()` |
| c) Relatório dos últimos 12 meses | `Imovel.relatorioAnual()` |
| d) Simulação do cadastro | classe `App` |

## Como executar

```
cd src
javac *.java
java App
```
