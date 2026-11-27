package biblioteca;

import java.util.ArrayList;

// Menu do Leitor: so consulta livros e gerencia seus proprios favoritos.
public class MenuLeitor {

    private Biblioteca biblioteca;
    private Leitor leitor;
    private OperacoesLivros livros;

    public MenuLeitor(Biblioteca biblioteca, Leitor leitor) {
        this.biblioteca = biblioteca;
        this.leitor = leitor;
        this.livros = new OperacoesLivros(biblioteca, leitor);
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n===== MENU LEITOR =====");
            System.out.println("Logado: " + leitor.getNome());
            System.out.println("1 - Listar livros");
            System.out.println("2 - Pesquisar livros");
            System.out.println("3 - Listar livros por categoria");
            System.out.println("4 - Ver detalhes de um livro");
            System.out.println("5 - Adicionar livro aos favoritos");
            System.out.println("6 - Ver meus favoritos");
            System.out.println("7 - Remover livro dos favoritos");
            System.out.println("8 - Alterar minha senha");
            System.out.println("0 - Sair (logout)");
            opcao = Entrada.lerInteiroEntre("Escolha uma opcao: ", 0, 8);

            switch (opcao) {
                case 1:
                    livros.listarLivros();
                    break;
                case 2:
                    livros.pesquisarLivros();
                    break;
                case 3:
                    livros.listarPorCategoria();
                    break;
                case 4:
                    livros.verDetalhes();
                    break;
                case 5:
                    adicionarFavorito();
                    break;
                case 6:
                    listarFavoritos();
                    break;
                case 7:
                    removerFavorito();
                    break;
                case 8:
                    alterarSenha();
                    break;
                case 0:
                    System.out.println("Saindo do perfil Leitor...");
                    break;
            }
        } while (opcao != 0);
    }

    private void adicionarFavorito() {
        if (!leitor.podeFavoritar()) {
            System.out.println("Acesso negado.");
            return;
        }
        livros.listarLivros();
        int id = Entrada.lerInteiro("Digite o ID do livro para favoritar: ");
        Livro livro = biblioteca.buscarLivroPorId(id);
        if (livro == null) {
            System.out.println("Livro nao encontrado.");
            return;
        }
        boolean adicionou = leitor.adicionarFavorito(livro);
        if (adicionou) {
            System.out.println("\"" + livro.getTitulo() + "\" foi adicionado aos favoritos!");
        } else {
            System.out.println("Esse livro ja esta nos seus favoritos.");
        }
    }

    private void listarFavoritos() {
        ArrayList<Livro> favoritos = leitor.getFavoritos();
        System.out.println("\n===== MEUS FAVORITOS =====");
        if (favoritos.size() == 0) {
            System.out.println("Voce ainda nao tem favoritos.");
            return;
        }
        for (int i = 0; i < favoritos.size(); i++) {
            favoritos.get(i).mostrarResumo();
        }
    }

    private void removerFavorito() {
        listarFavoritos();
        if (leitor.getFavoritos().size() == 0) {
            return;
        }
        int id = Entrada.lerInteiro("Digite o ID do livro para remover: ");
        Livro livro = biblioteca.buscarLivroPorId(id);
        if (livro == null) {
            System.out.println("Livro nao encontrado.");
            return;
        }
        boolean removeu = leitor.removerFavorito(livro);
        if (removeu) {
            System.out.println("Livro removido dos favoritos.");
        } else {
            System.out.println("Esse livro nao esta nos seus favoritos.");
        }
    }

    private void alterarSenha() {
        String senhaAtual = Entrada.lerTexto("Senha atual: ");
        if (!leitor.senhaCorreta(senhaAtual)) {
            System.out.println("Senha atual incorreta.");
            return;
        }
        String novaSenha = Entrada.lerSenhaNova("Nova senha (minimo 6 caracteres): ");
        leitor.setSenha(novaSenha);
        System.out.println("Senha alterada com sucesso!");
    }
}
