package atividades;

import java.util.ArrayList;
import java.util.List;

public class Vendedor {
    private String nome;
    private String matricula;
    private List<Pedido> pedidos = new ArrayList<>();

    public Vendedor(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public void emitirPedido(Pedido pedido) {
        pedidos.add(pedido);
    }
}