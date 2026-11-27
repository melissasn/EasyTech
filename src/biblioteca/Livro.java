package biblioteca;

public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private String sinopse;
    private Categoria categoria;

    public Livro(int id, String titulo, String autor, String isbn,
                 int anoPublicacao, String sinopse, Categoria categoria) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.sinopse = sinopse;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    // Mostra uma linha resumida do livro (usado nas listagens)
    public void mostrarResumo() {
        System.out.println("[" + id + "] " + titulo + " - " + autor
                + " (" + anoPublicacao + ") | " + categoria.getNome());
    }

    // Mostra todos os dados do livro
    public void mostrarDetalhes() {
        System.out.println("----------------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
        System.out.println("Ano: " + anoPublicacao);
        System.out.println("Categoria: " + categoria.getNome());
        System.out.println("Sinopse: " + sinopse);
        System.out.println("----------------------------------------");
    }
}
