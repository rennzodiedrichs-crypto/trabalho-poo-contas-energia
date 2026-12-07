public class ContaEnergia {
    private String mes;
    private int leituraAnterior;
    private int leituraAtual;

    public ContaEnergia(String mes, int leituraAnterior, int leituraAtual) {
        this.mes = mes;
        this.leituraAnterior = leituraAnterior;
        if (leituraAtual < leituraAnterior) {
            System.out.println("Leitura invalida no mes " + mes + ", a leitura atual nao pode ser menor que a anterior");
            this.leituraAtual = leituraAnterior;
        } else {
            this.leituraAtual = leituraAtual;
        }
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public int getLeituraAnterior() {
        return leituraAnterior;
    }

    public int getLeituraAtual() {
        return leituraAtual;
    }

    public int consumo() {
        return leituraAtual - leituraAnterior;
    }

    public double calcularValor() {
        double valorConsumo = consumo() * 0.92;
        if (consumo() < 90) {
            return valorConsumo;
        }
        double iluminacao = valorConsumo * 0.025;
        double soma = valorConsumo + iluminacao;
        double icms = soma * 0.22;
        return soma + icms;
    }

    public ContaEnergia maisCara(ContaEnergia outra) {
        if (this.calcularValor() > outra.calcularValor()) {
            return this;
        } else {
            return outra;
        }
    }

    public String resumo() {
        double valor = Math.round(calcularValor() * 100) / 100.0;
        return "Mes: " + mes + " | Consumo: " + consumo() + " KWh | Valor: R$ " + valor;
    }
}
