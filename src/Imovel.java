public class Imovel {
    private int codigoRegistro;
    private String proprietario;
    private ContaEnergia[] contas;
    private int quantidadeContas;

    public static final int MAXIMO_CONTAS = 12;

    public Imovel(int codigoRegistro, String proprietario) {
        this.codigoRegistro = codigoRegistro;
        this.proprietario = proprietario;
        this.contas = new ContaEnergia[MAXIMO_CONTAS];
        this.quantidadeContas = 0;
    }

    public int getCodigoRegistro() {
        return codigoRegistro;
    }

    public void setCodigoRegistro(int codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public int getQuantidadeContas() {
        return quantidadeContas;
    }

    public void adicionarConta(ContaEnergia conta) {
        if (quantidadeContas < MAXIMO_CONTAS) {
            contas[quantidadeContas] = conta;
            quantidadeContas++;
        } else {
            for (int i = 0; i < MAXIMO_CONTAS - 1; i++) {
                contas[i] = contas[i + 1];
            }
            contas[MAXIMO_CONTAS - 1] = conta;
        }
    }

    public double calcularValorMedio() {
        if (quantidadeContas == 0) {
            return 0;
        }
        double soma = 0;
        for (int i = 0; i < quantidadeContas; i++) {
            soma = soma + contas[i].calcularValorTotal();
        }
        return soma / quantidadeContas;
    }

    public ContaEnergia contaMaisCara() {
        if (quantidadeContas == 0) {
            return null;
        }
        ContaEnergia maisCara = contas[0];
        for (int i = 1; i < quantidadeContas; i++) {
            maisCara = ContaEnergia.compararContas(maisCara, contas[i]);
        }
        return maisCara;
    }

    public double valorContaMaisCara() {
        ContaEnergia maisCara = contaMaisCara();
        if (maisCara == null) {
            return 0;
        }
        return maisCara.calcularValorTotal();
    }

    public void relatorioContasAcimaDaMedia() {
        System.out.println("### CONTAS ACIMA DA MEDIA - IMOVEL " + codigoRegistro + " ###");
        if (quantidadeContas == 0) {
            System.out.println("Nao ha contas cadastradas");
            return;
        }
        double media = calcularValorMedio();
        System.out.println("Valor medio: R$ " + String.format("%.2f", media));
        int encontradas = 0;
        for (int i = 0; i < quantidadeContas; i++) {
            if (contas[i].calcularValorTotal() > media) {
                System.out.println(contas[i].resumo());
                encontradas++;
            }
        }
        if (encontradas == 0) {
            System.out.println("Nenhuma conta acima da media");
        }
    }

    public void relatorioAnual() {
        System.out.println("### RESUMO ANUAL - IMOVEL " + codigoRegistro + " - " + proprietario + " ###");
        if (quantidadeContas == 0) {
            System.out.println("Nao ha contas cadastradas");
            return;
        }
        int consumoTotal = 0;
        double valorTotal = 0;
        for (int i = 0; i < quantidadeContas; i++) {
            System.out.println(contas[i].resumo());
            consumoTotal = consumoTotal + contas[i].calcularConsumo();
            valorTotal = valorTotal + contas[i].calcularValorTotal();
        }
        System.out.println("Consumo total: " + consumoTotal + " KWh");
        System.out.println("Valor total pago: R$ " + String.format("%.2f", valorTotal));
        System.out.println("Valor medio: R$ " + String.format("%.2f", calcularValorMedio()));
        System.out.println("Conta mais cara: R$ " + String.format("%.2f", valorContaMaisCara())
                + " (" + contaMaisCara().getMesReferencia() + ")");
    }

    @Override
    public String toString() {
        return "Imovel{" +
                "codigoRegistro=" + codigoRegistro +
                ", proprietario='" + proprietario + '\'' +
                ", quantidadeContas=" + quantidadeContas +
                '}';
    }
}
