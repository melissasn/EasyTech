package biblioteca;

import java.util.ArrayList;

// Guarda as listas de usuarios, livros e categorias (os "dados" do sistema)
// e tem os metodos de busca e as regras de negocio basicas.
// Os dados ficam so na memoria: ao fechar o programa eles voltam ao inicial.
public class Biblioteca {

    private ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
    private ArrayList<Livro> livros = new ArrayList<Livro>();
    private ArrayList<Categoria> categorias = new ArrayList<Categoria>();

    // Contadores para gerar o id de cada novo registro
    private int proximoIdUsuario = 1;
    private int proximoIdLivro = 1;
    private int proximoIdCategoria = 1;

    public Biblioteca() {
        carregarDadosIniciais();
    }

    // ---------- Geracao de ids ----------

    public int gerarIdUsuario() {
        int id = proximoIdUsuario;
        proximoIdUsuario++;
        return id;
    }

    public int gerarIdLivro() {
        int id = proximoIdLivro;
        proximoIdLivro++;
        return id;
    }

    public int gerarIdCategoria() {
        int id = proximoIdCategoria;
        proximoIdCategoria++;
        return id;
    }

    // ---------- Acesso as listas ----------

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    // ---------- Buscas ----------

    public Usuario buscarUsuarioPorEmail(String email) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getEmail().equalsIgnoreCase(email)) {
                return usuarios.get(i);
            }
        }
        return null;
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == id) {
                return usuarios.get(i);
            }
        }
        return null;
    }

    public Livro buscarLivroPorId(int id) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getId() == id) {
                return livros.get(i);
            }
        }
        return null;
    }

    public Categoria buscarCategoriaPorId(int id) {
        for (int i = 0; i < categorias.size(); i++) {
            if (categorias.get(i).getId() == id) {
                return categorias.get(i);
            }
        }
        return null;
    }

    public Categoria buscarCategoriaPorNome(String nome) {
        for (int i = 0; i < categorias.size(); i++) {
            if (categorias.get(i).getNome().equalsIgnoreCase(nome)) {
                return categorias.get(i);
            }
        }
        return null;
    }

    // Devolve o livro que tem esse ISBN (ou null se nao existir)
    public Livro buscarLivroPorIsbn(String isbn) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getIsbn().equalsIgnoreCase(isbn)) {
                return livros.get(i);
            }
        }
        return null;
    }

    // Procura livros cujo titulo OU autor contenha o texto digitado
    public ArrayList<Livro> pesquisarLivros(String texto) {
        ArrayList<Livro> encontrados = new ArrayList<Livro>();
        String busca = texto.toLowerCase();
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            boolean achouTitulo = livro.getTitulo().toLowerCase().contains(busca);
            boolean achouAutor = livro.getAutor().toLowerCase().contains(busca);
            if (achouTitulo || achouAutor) {
                encontrados.add(livro);
            }
        }
        return encontrados;
    }

    // ---------- Regras de negocio ----------

    // Conta quantos livros pertencem a uma categoria
    public int contarLivrosDaCategoria(Categoria categoria) {
        int total = 0;
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getCategoria().getId() == categoria.getId()) {
                total++;
            }
        }
        return total;
    }

    // Conta quantos administradores ativos existem
    public int contarAdministradoresAtivos() {
        int total = 0;
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario usuario = usuarios.get(i);
            if (usuario.getPerfil().equals("Administrador") && usuario.isAtivo()) {
                total++;
            }
        }
        return total;
    }

    // Ao excluir um livro, ele tambem precisa sair dos favoritos de todos os leitores
    public void removerLivro(Livro livro) {
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario usuario = usuarios.get(i);
            if (usuario instanceof Leitor) {
                Leitor leitor = (Leitor) usuario;
                leitor.removerFavorito(livro);
            }
        }
        livros.remove(livro);
    }

    // ---------- Dados iniciais para testar o sistema ----------

    private void carregarDadosIniciais() {
        usuarios.add(new Administrador(gerarIdUsuario(), "Admin Geral", "admin@biblioteca.com", "admin123"));
        usuarios.add(new Bibliotecario(gerarIdUsuario(), "Maria Bibliotecaria", "biblio@biblioteca.com", "biblio123"));
        usuarios.add(new Leitor(gerarIdUsuario(), "Joao Leitor", "leitor@biblioteca.com", "leitor123"));

        Categoria tecnologia = new Categoria(gerarIdCategoria(), "Tecnologia e Programacao");
        Categoria ficcao = new Categoria(gerarIdCategoria(), "Ficcao Cientifica");
        Categoria romance = new Categoria(gerarIdCategoria(), "Romance");
        categorias.add(tecnologia);
        categorias.add(ficcao);
        categorias.add(romance);
        categorias.add(new Categoria(gerarIdCategoria(), "Historia e Biografia"));
        categorias.add(new Categoria(gerarIdCategoria(), "Ciencia e Educacao"));

        livros.add(new Livro(gerarIdLivro(), "Codigo Limpo", "Robert C. Martin", "978-8576082675", 2009,
                "Praticas para escrever codigos legiveis e sustentaveis.", tecnologia));
        livros.add(new Livro(gerarIdLivro(), "Duna", "Frank Herbert", "978-8576573135", 2017,
                "Jornada no planeta desertico Arrakis, com politica, religiao e ecologia.", ficcao));
        livros.add(new Livro(gerarIdLivro(), "Dom Casmurro", "Machado de Assis", "978-8535910663", 1899,
                "A historia de Bentinho e Capitu e a eterna duvida sobre a traicao.", romance));
    }
}
