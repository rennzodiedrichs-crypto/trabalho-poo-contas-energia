# Trabalho de Implementação 01 - POO

Análise e Desenvolvimento de Sistemas - IFTO

Sistema de gestão de contas de energia de imóveis de um condomínio.

## 1) Diagrama de classes UML

```mermaid
classDiagram
    class ContaEnergia {
        -String mesReferencia
        -int leituraAnterior
        -int leituraAtual
        +double TARIFA = 0.92$
        +double ILUMINACAO_PUBLICA = 0.025$
        +double ICMS = 0.22$
        +int CONSUMO_ISENTO = 90$
        +ContaEnergia(String mesReferencia, int leituraAnterior, int leituraAtual)
        +getMesReferencia() String
        +setMesReferencia(String mesReferencia) void
        +getLeituraAnterior() int
        +getLeituraAtual() int
        +calcularConsumo() int
        +calcularValorConsumo() double
        +calcularIluminacaoPublica() double
        +calcularIcms() double
        +calcularValorTotal() double
        +maisCaraQue(ContaEnergia outra) boolean
        +compararContas(ContaEnergia conta1, ContaEnergia conta2)$ ContaEnergia
        +resumo() String
        +toString() String
    }

    class Imovel {
        -int codigoRegistro
        -String proprietario
        -ContaEnergia[] contas
        -int quantidadeContas
        +int MAXIMO_CONTAS = 12$
        +Imovel(int codigoRegistro, String proprietario)
        +getCodigoRegistro() int
        +setCodigoRegistro(int codigoRegistro) void
        +getProprietario() String
        +setProprietario(String proprietario) void
        +getQuantidadeContas() int
        +adicionarConta(ContaEnergia conta) void
        +calcularValorMedio() double
        +contaMaisCara() ContaEnergia
        +valorContaMaisCara() double
        +relatorioContasAcimaDaMedia() void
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

## Regras implementadas

- Consumo (KWh) = leitura atual - leitura anterior
- A leitura atual não pode ser menor que a anterior
- Valor do consumo = consumo x R$ 0,92
- Iluminação pública = 2,5% do valor do consumo
- ICMS = 22% sobre (valor do consumo + iluminação pública)
- Consumo abaixo de 90 KWh: paga só o valor do consumo
- Cada imóvel guarda as contas dos últimos 12 meses

## 2) Métodos pedidos

| Item | Método |
|------|--------|
| a) Valor a ser pago de uma conta | `ContaEnergia.calcularValorTotal()` |
| b) Relatório das contas acima da média | `Imovel.relatorioContasAcimaDaMedia()` |
| c) Relatório dos últimos 12 meses | `Imovel.relatorioAnual()` |
| d) Simulação do cadastro | classe `App` |

## Como executar

```
cd src
javac *.java
java App
```
