public class ContaEnergia {
    private String mesReferencia;
    private int leituraAnterior;
    private int leituraAtual;

    public static final double TARIFA = 0.92;
    public static final double ILUMINACAO_PUBLICA = 0.025;
    public static final double ICMS = 0.22;
    public static final int CONSUMO_ISENTO = 90;

    public ContaEnergia(String mesReferencia, int leituraAnterior, int leituraAtual) {
        if (leituraAtual < leituraAnterior) {
            throw new IllegalArgumentException("A leitura atual nao pode ser menor que a leitura anterior");
        }
        this.mesReferencia = mesReferencia;
        this.leituraAnterior = leituraAnterior;
        this.leituraAtual = leituraAtual;
    }

    public String getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(String mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public int getLeituraAnterior() {
        return leituraAnterior;
    }

    public int getLeituraAtual() {
        return leituraAtual;
    }

    public int calcularConsumo() {
        return leituraAtual - leituraAnterior;
    }

    public double calcularValorConsumo() {
        return calcularConsumo() * TARIFA;
    }

    public double calcularIluminacaoPublica() {
        if (calcularConsumo() < CONSUMO_ISENTO) {
            return 0;
        }
        return calcularValorConsumo() * ILUMINACAO_PUBLICA;
    }

    public double calcularIcms() {
        if (calcularConsumo() < CONSUMO_ISENTO) {
            return 0;
        }
        return (calcularValorConsumo() + calcularIluminacaoPublica()) * ICMS;
    }

    public double calcularValorTotal() {
        return calcularValorConsumo() + calcularIluminacaoPublica() + calcularIcms();
    }

    public boolean maisCaraQue(ContaEnergia outra) {
        return this.calcularValorTotal() > outra.calcularValorTotal();
    }

    public static ContaEnergia compararContas(ContaEnergia conta1, ContaEnergia conta2) {
        if (conta1.maisCaraQue(conta2)) {
            return conta1;
        } else {
            return conta2;
        }
    }

    public String resumo() {
        return "Mes: " + mesReferencia
                + " | Consumo: " + calcularConsumo() + " KWh"
                + " | Valor total: R$ " + String.format("%.2f", calcularValorTotal());
    }

    @Override
    public String toString() {
        return "ContaEnergia{" +
                "mesReferencia='" + mesReferencia + '\'' +
                ", leituraAnterior=" + leituraAnterior +
                ", leituraAtual=" + leituraAtual +
                ", consumo=" + calcularConsumo() +
                ", valorTotal=" + String.format("%.2f", calcularValorTotal()) +
                '}';
    }
}
