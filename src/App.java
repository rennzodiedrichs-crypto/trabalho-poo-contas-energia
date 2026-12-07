public class App {
    public static void main(String[] args) {
        Imovel apto101 = new Imovel(101, "Eva da Silva");
        apto101.addConta(new ContaEnergia("01/2026", 1000, 1150));
        apto101.addConta(new ContaEnergia("02/2026", 1150, 1290));
        apto101.addConta(new ContaEnergia("03/2026", 1290, 1370));
        apto101.addConta(new ContaEnergia("04/2026", 1370, 1530));
        apto101.addConta(new ContaEnergia("05/2026", 1530, 1700));
        apto101.addConta(new ContaEnergia("06/2026", 1700, 1820));
        apto101.addConta(new ContaEnergia("07/2026", 1820, 1905));
        apto101.addConta(new ContaEnergia("08/2026", 1905, 2060));
        apto101.addConta(new ContaEnergia("09/2026", 2060, 2240));
        apto101.addConta(new ContaEnergia("10/2026", 2240, 2380));
        apto101.addConta(new ContaEnergia("11/2026", 2380, 2510));
        apto101.addConta(new ContaEnergia("12/2026", 2510, 2700));

        Imovel apto102 = new Imovel(102, "Adao da Costa");
        apto102.addConta(new ContaEnergia("01/2026", 500, 580));
        apto102.addConta(new ContaEnergia("02/2026", 580, 670));
        apto102.addConta(new ContaEnergia("03/2026", 670, 745));
        apto102.addConta(new ContaEnergia("04/2026", 745, 860));
        apto102.addConta(new ContaEnergia("05/2026", 860, 940));
        apto102.addConta(new ContaEnergia("06/2026", 940, 1030));
        apto102.addConta(new ContaEnergia("07/2026", 1030, 1100));
        apto102.addConta(new ContaEnergia("08/2026", 1100, 1210));
        apto102.addConta(new ContaEnergia("09/2026", 1210, 1295));
        apto102.addConta(new ContaEnergia("10/2026", 1295, 1400));
        apto102.addConta(new ContaEnergia("11/2026", 1400, 1480));
        apto102.addConta(new ContaEnergia("12/2026", 1480, 1570));

        Imovel[] imoveis = {apto101, apto102};
        for (Imovel im : imoveis) {
            System.out.println(im);
            im.relatorioAnual();
            System.out.println("----------------");
            im.relatorioAcimaDaMedia();
            System.out.println("################");
        }

        ContaEnergia c1 = new ContaEnergia("11/2026", 2380, 2510);
        ContaEnergia c2 = new ContaEnergia("11/2026", 1400, 1480);
        System.out.println("Valor a pagar da conta 1: R$ " + c1.calcularValor());
        System.out.println("Valor a pagar da conta 2: R$ " + c2.calcularValor());
        System.out.println("A mais cara foi: " + c1.maisCara(c2).resumo());

        ContaEnergia errada = new ContaEnergia("01/2027", 2700, 2600);
        System.out.println(errada.resumo());
    }
}
