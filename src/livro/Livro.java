package livro;

public class Livro {

    private String titulo;
    private String autor;
    private double preco;

    // Construtor
    public Livro(String titulo, String autor, double preco) {

        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
    }

    // Getter do título
    public String getTitulo() {
        return titulo;
    }

    // Setter do título
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Getter do autor
    public String getAutor() {
        return autor;
    }

    // Setter do autor
    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Getter do preço
    public double getPreco() {
        return preco;
    }

    // Setter do preço
    public void setPreco(double preco) {
        this.preco = preco;
    }

    // Exibir informações do livro
    @Override
    public String toString() {

        return "Título: " + titulo +
               " | Autor: " + autor +
               " | Preço: R$ " + preco;
    }
}