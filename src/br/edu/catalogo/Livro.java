package br.edu.catalogo;

public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;

    // Construtor com parâmetros para inicializar os dados do livro
    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo + " | Autor: " + autor + " | Ano: " + anoPublicacao);
    }
}