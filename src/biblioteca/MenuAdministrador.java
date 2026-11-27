package biblioteca;

// Menu do Administrador: acesso completo (usuarios + acervo).
public class MenuAdministrador {

    private Usuario usuario;
    private OperacoesLivros livros;
    private OperacoesCategorias categorias;
    private OperacoesUsuarios usuarios;

    public MenuAdministrador(Biblioteca biblioteca, Usuario usuario) {
        this.usuario = usuario;
        this.livros = new OperacoesLivros(biblioteca, usuario);
        this.categorias = new OperacoesCategorias(biblioteca, usuario);
        this.usuarios = new OperacoesUsuarios(biblioteca, usuario);
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n===== MENU ADMINISTRADOR =====");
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
            System.out.println("--- Usuarios ---");
            System.out.println("10 - Listar usuarios");
            System.out.println("11 - Cadastrar usuario");
            System.out.println("12 - Alterar usuario");
            System.out.println("13 - Ativar/Desativar usuario");
            System.out.println("14 - Excluir usuario");
            System.out.println("15 - Relatorio geral");
            System.out.println("0 - Sair (logout)");
            opcao = Entrada.lerInteiroEntre("Escolha uma opcao: ", 0, 15);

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
                case 10:
                    usuarios.listarUsuarios();
                    break;
                case 11:
                    usuarios.cadastrarUsuario();
                    break;
                case 12:
                    usuarios.alterarUsuario();
                    break;
                case 13:
                    usuarios.alterarSituacao();
                    break;
                case 14:
                    usuarios.excluirUsuario();
                    break;
                case 15:
                    usuarios.mostrarRelatorio();
                    break;
                case 0:
                    System.out.println("Saindo do perfil Administrador...");
                    break;
            }
        } while (opcao != 0);
    }
}
