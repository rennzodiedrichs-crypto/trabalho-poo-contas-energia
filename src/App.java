public class App {

    public static void main(String[] args){
        Imovel imovel1 = new Imovel(101, "Eva da Silva");
          Imovel imovel2 = new Imovel(102,"Adao da Costa");

        imovel1.addConta(new ContaEnergia("01/2026", 1000, 1150));
        imovel1.addConta(new ContaEnergia("02/2026", 1150, 1290));
           imovel1.addConta(new ContaEnergia("03/2026", 1290, 1370));
        imovel1.addConta(new ContaEnergia("04/2026",1370,1530));
         imovel1.addConta(new ContaEnergia("05/2026", 1530, 1700));
        imovel1.addConta(new ContaEnergia("06/2026", 1700, 1820));
        imovel1.addConta(new ContaEnergia("07/2026", 1820, 1905));
      imovel1.addConta(new ContaEnergia("08/2026", 1905, 2060));
        imovel1.addConta(new ContaEnergia("09/2026",2060, 2240));
        imovel1.addConta(new ContaEnergia("10/2026", 2240, 2380));
            imovel1.addConta(new ContaEnergia("11/2026", 2380, 2510));
        imovel1.addConta(new ContaEnergia("12/2026", 2510, 2700));

        imovel2.addConta(new ContaEnergia("01/2026", 500, 580));
      imovel2.addConta(new ContaEnergia("02/2026", 580, 670));
        imovel2.addConta(new ContaEnergia("03/2026",670,745));
        imovel2.addConta(new ContaEnergia("04/2026", 745, 860));
          imovel2.addConta(new ContaEnergia("05/2026", 860, 940));
        imovel2.addConta(new ContaEnergia("06/2026", 940, 1030));
        imovel2.addConta(new ContaEnergia("07/2026", 1030, 1100));
           imovel2.addConta(new ContaEnergia("08/2026", 1100, 1210));
        imovel2.addConta(new ContaEnergia("09/2026", 1210, 1295));
        imovel2.addConta(new ContaEnergia("10/2026",1295, 1400));
       imovel2.addConta(new ContaEnergia("11/2026", 1400, 1480));
        imovel2.addConta(new ContaEnergia("12/2026", 1480, 1570));

        Imovel[] lista = {imovel1, imovel2};
        for(Imovel i: lista)
        {
            System.out.println(i);
          i.relatorioAnual();
                System.out.println("");
            i.relatorioAcimaDaMedia();
              System.out.println("---------");
        }

        ContaEnergia c1 = new ContaEnergia("11/2026", 2380, 2510);
     ContaEnergia c2 = new ContaEnergia("11/2026",1400,1480);
          ContaEnergia maior = c1.maisCara(c2);
        System.out.println("Valor a pagar conta 1: R$ "+c1.calcularValor());
           System.out.println("Valor a pagar conta 2: R$ "+ c2.calcularValor());
        System.out.println("A conta mais cara foi a do valor de R$ "+maior.calcularValor());

     System.out.println("testando leitura errada");
       ContaEnergia teste = new ContaEnergia("01/2027", 2700, 2600);
        System.out.println(teste.resumo());
    }
}
