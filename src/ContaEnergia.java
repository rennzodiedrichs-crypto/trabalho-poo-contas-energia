public class ContaEnergia {

    private String mes;
      private int leituraAnterior;
    private int leituraAtual;
     private double tarifa = 0.92;

    public ContaEnergia(String mes, int leituraAnterior, int leituraAtual){
        this.mes = mes;
           this.leituraAnterior = leituraAnterior;
        if(leituraAtual<leituraAnterior){
            System.out.println("Leitura invalida no mes "+mes+" a leitura atual nao pode ser menor que a anterior!!");
              this.leituraAtual = leituraAnterior;
        }
        else{
            this.leituraAtual=leituraAtual;
         }
    }

    public String getMes() {
        return mes;
    }
    public int getLeituraAtual(){
      return leituraAtual;
    }


    public void setMes(String mes) {
        this.mes = mes;
    }

    public int getLeituraAnterior()
    {
        return leituraAnterior;
    }

    public int consumo(){
        int c = leituraAtual - leituraAnterior;
          return c;
    }

    public double calcularValor() {
          double valorConsumo = consumo()*tarifa;
        double total = 0;
        if (consumo() < 90){
            total = valorConsumo;
               return total;
        }
           double ilum = valorConsumo*0.025;
      double soma = valorConsumo+ilum;
             double icms = soma * 0.22;
         total = soma + icms;
        return total;
    }

    public ContaEnergia maisCara(ContaEnergia outra){
        if(this.calcularValor() > outra.calcularValor())
            return this;
        else {
              return outra;
        }
    }
    public String resumo(){
        double v = Math.round(calcularValor()*100)/100.0;
          return "Mes: "+ mes +"  Consumo: "+consumo()+" KWh   Valor: R$ "+v;
    }
}
