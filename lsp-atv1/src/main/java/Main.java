import model.Pedido;
import service.EstrategiaDeFrete;
import service.FreteGratis;
import service.FretePadrao;
import service.ProcessadorDePagamento;

public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido(100);

        ProcessadorDePagamento processador = new ProcessadorDePagamento();

        EstrategiaDeFrete fretePadrao = new FretePadrao();
        EstrategiaDeFrete freteGratis = new FreteGratis();

        double valorComFretePadrao = processador.calcularValorFinal(pedido, fretePadrao);
        double valorComFreteGratis = processador.calcularValorFinal(pedido, freteGratis);

        System.out.println("Valor com frete padrão: " + valorComFretePadrao);
        System.out.println("Valor com frete grátis: " + valorComFreteGratis);
    }
}