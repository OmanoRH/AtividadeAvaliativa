package atividades;

public class Main {
    public static void main(String[] args) {
        // Questão 1
        Funcionario f1 = new Funcionario("001", "João", 3000);
        f1.exibirContracheque();

        // Questão 2
        ContaBancaria c1 = new ContaBancaria("123", "Maria");
        ContaBancaria c2 = new ContaBancaria("456", "Pedro");
        c1.depositar(500);
        c1.transferir(c2, 200);
        c1.consultarSaldo();
        c2.consultarSaldo();

        // Questão 3
        Filme filme = new Filme("Matrix", "Ficção", 1999, 136);
        filme.exibirDetalhes();
        filme.avaliar(9);
        filme.avaliar(10);
        System.out.println("Média das avaliações: " + filme.calcularMediaAvaliacoes());

        // Questão 4
        Medico m1 = new ClinicoGeral("Dr. Carlos", "CRM123");
        Medico m2 = new Cirurgiao("Dr. Ana", "CRM456");
        m1.atender();
        m2.atender();
    }
}