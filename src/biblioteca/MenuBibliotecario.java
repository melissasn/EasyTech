package biblioteca;

// Menu do Bibliotecario: cuida do acervo (livros e categorias).
// Repare que NAO existe nenhuma opcao de usuarios aqui.
public class MenuBibliotecario {

    private Usuario usuario;
    private OperacoesLivros livros;
    private OperacoesCategorias categorias;

    public MenuBibliotecario(Biblioteca biblioteca, Usuario usuario) {
        this.usuario = usuario;
        this.livros = new OperacoesLivros(biblioteca, usuario);
        this.categorias = new OperacoesCategorias(biblioteca, usuario);
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n===== MENU BIBLIOTECARIO =====");
            System.out.println("Logado: " + usuario.getNome());
            System.out.println("--- Livros ---");
            System.out.println("1 - Listar livros");
            System.out.println("2 - Pesquisar livros");
            System.out.println("3 - Cadastrar livro");
            System.out.println("4 - Alterar livro");
            System.out.println("5 - Excluir livro");
            System.out.println("--- Categorias ---");
            System.out.println("6 - Listar categorias");
            System.out.println("7 - Cadastrar categoria");
            System.out.println("8 - Alterar categoria");
            System.out.println("9 - Excluir categoria");
            System.out.println("0 - Sair (logout)");
            opcao = Entrada.lerInteiroEntre("Escolha uma opcao: ", 0, 9);

            switch (opcao) {
                case 1:
                    livros.listarLivros();
                    break;
                case 2:
                    livros.pesquisarLivros();
                    break;
                case 3:
                    livros.cadastrarLivro();
                    break;
                case 4:
                    livros.alterarLivro();
                    break;
                case 5:
                    livros.excluirLivro();
                    break;
                case 6:
                    categorias.listarCategorias();
                    break;
                case 7:
                    categorias.cadastrarCategoria();
                    break;
                case 8:
                    categorias.alterarCategoria();
                    break;
                case 9:
                    categorias.excluirCategoria();
                    break;
                case 0:
                    System.out.println("Saindo do perfil Bibliotecario...");
                    break;
            }
        } while (opcao != 0);
    }
}
