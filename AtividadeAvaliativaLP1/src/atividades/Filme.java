package atividades;

public class Filme {
    private String nome;
    private String genero;
    private int ano;
    private int duracao;
    private int somaNotas;
    private int qtdAvaliacoes;

    public Filme(String nome, String genero, int ano, int duracao) {
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
        this.duracao = duracao;
    }

    public void exibirDetalhes() {
        System.out.println("Título: " + nome);
        System.out.println("Gênero: " + genero);
        System.out.println("Ano: " + ano);
        System.out.println("Duração: " + duracao + " min");
    }

    public void avaliar(int nota) {
        if (nota >= 0 && nota <= 10) {
            somaNotas += nota;
            qtdAvaliacoes++;
            System.out.println("Avaliação registrada!");
        } else {
            System.out.println("Nota inválida. Digite entre 0 e 10.");
        }
    }

    public double calcularMediaAvaliacoes() {
        if (qtdAvaliacoes == 0) return 0;
        return (double) somaNotas / qtdAvaliacoes;
    }
}