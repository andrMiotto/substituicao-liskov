package service;

public class FretePadrao implements EstrategiaDeFrete {
    @Override
    public double calcularValorFinal(double valorBruto) {
        return valorBruto + 20.0;
    }
}
