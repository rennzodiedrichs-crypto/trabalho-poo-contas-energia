public class Imovel {
    private int codigo;
      private String proprietario;
    private ContaEnergia[] contas = new ContaEnergia[12];
    private int qtd=0;

    public Imovel(int codigo, String proprietario) {
        this.codigo = codigo;
          this.proprietario = proprietario;
    }

    public int getCodigo(){
        return codigo;
    }
    public void setCodigo(int codigo) {
           this.codigo = codigo;
    }
    public String getProprietario() {
        return proprietario;
    }


    public void setProprietario(String proprietario){
        this.proprietario = proprietario;
     }

    public void addConta(ContaEnergia conta){
        if(qtd<12){
              contas[qtd]=conta;
            qtd++;
        } else
        {
            System.out.println("ja tem 12 contas nesse imovel");
        }
    }

    public double media(){
        double soma=0;
        if (qtd==0){
           return 0;
        }
        for(int i=0;i<qtd;i++){
                soma = soma + contas[i].calcularValor();
        }
          double med = soma/qtd;
        return med;
    }

    public ContaEnergia contaMaisCara() {
        ContaEnergia aux = contas[0];
        for (int i = 1; i < qtd; i++)
        {
            aux = aux.maisCara(contas[i]);
        }
    return aux;
    }

    public void relatorioAcimaDaMedia(){
        double m = media();
        int cont = 0;
          System.out.println("Contas acima da media do imovel "+codigo);
        System.out.println("media: R$ "+Math.round(m*100)/100.0);
        for(int i=0; i<qtd; i++){
            if(contas[i].calcularValor() > m){
                  System.out.println(contas[i].resumo());
                cont++;
            }
        }
        if(cont==0)
            System.out.println("Nenhuma conta acima da media");
    }

    public void relatorioAnual(){
        System.out.println("Resumo anual do imovel "+ codigo +" - "+proprietario);
        for (int i=0;i<qtd;i++) {
           System.out.println(i+1 + " - " + contas[i].resumo());
        }
            System.out.println("Conta mais cara: "+contaMaisCara().resumo());
    }

    @Override
    public String toString() {
        return "Imovel{" +
                "codigo=" + codigo +
                ", proprietario='" + proprietario + '\'' +
                '}';
    }
}
