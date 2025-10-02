package atividades;

public class Pedido {
    private int numero;
    private String data;
    private double valorTotal;

    public Pedido(int numero, String data, double valorTotal) {
        this.numero = numero;
        this.data = data;
        this.valorTotal = valorTotal;
    }
}