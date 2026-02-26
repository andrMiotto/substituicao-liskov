package model;

public class Pedido {
    public double valorBruto;
    protected double valorFinal;
    protected double valorFrete = 0.0;

    public Pedido(double valorBruto) {
        this.valorBruto = valorBruto;
        this.valorFinal = valorBruto;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public double getValorBruto() {
        return valorFinal;

    }
}