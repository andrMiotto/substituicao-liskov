package service;

import model.Pedido;

public class FreteGratis implements EstrategiaDeFrete {

    @Override
    public double calcularValorFinal(double valorBruto) {
        return valorBruto;
    }
}
