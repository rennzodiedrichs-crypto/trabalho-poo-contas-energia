public class Imovel {
    private int codigo;
    private String proprietario;
    private ContaEnergia[] contas = new ContaEnergia[12];
    private int qtd = 0;

    public Imovel(int codigo, String proprietario) {
        this.codigo = codigo;
        this.proprietario = proprietario;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public void addConta(ContaEnergia conta) {
        if (qtd < 12) {
            contas[qtd] = conta;
            qtd++;
        } else {
            System.out.println("O imovel ja tem as 12 contas cadastradas");
        }
    }

    public double media() {
        if (qtd == 0) {
            return 0;
        }
        double soma = 0;
        for (int i = 0; i < qtd; i++) {
            soma = soma + contas[i].calcularValor();
        }
        return soma / qtd;
    }

    public ContaEnergia contaMaisCara() {
        ContaEnergia maior = contas[0];
        for (int i = 1; i < qtd; i++) {
            maior = maior.maisCara(contas[i]);
        }
        return maior;
    }

    public void relatorioAcimaDaMedia() {
        double media = media();
        System.out.println("Contas acima da media - Imovel " + codigo);
        System.out.println("Media: R$ " + Math.round(media * 100) / 100.0);
        for (int i = 0; i < qtd; i++) {
            if (contas[i].calcularValor() > media) {
                System.out.println(contas[i].resumo());
            }
        }
    }

    public void relatorioAnual() {
        System.out.println("Resumo anual - Imovel " + codigo + " - " + proprietario);
        for (int i = 0; i < qtd; i++) {
            System.out.println(contas[i].resumo());
        }
        System.out.println("Conta mais cara: " + contaMaisCara().resumo());
    }

    @Override
    public String toString() {
        return "Imovel{" +
                "codigo=" + codigo +
                ", proprietario='" + proprietario + '\'' +
                '}';
    }
}
