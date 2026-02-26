package service;

import model.Pedido;

public class ProcessadorDePagamento {
    public double calcularValorFinal(Pedido pedido, EstrategiaDeFrete estrategia) {
        return estrategia.calcularValorFinal(pedido.getValorBruto());
    }
}