package biblioteca;

import java.util.ArrayList;

// Operacoes com livros: listar, pesquisar, cadastrar, alterar e excluir.
// Listar e pesquisar servem para todos os perfis;
// cadastrar, alterar e excluir so sao chamados pelos menus de Administrador e Bibliotecario.
public class OperacoesLivros {

    private Biblioteca biblioteca;
    private Usuario usuarioLogado;

    public OperacoesLivros(Biblioteca biblioteca, Usuario usuarioLogado) {
        this.biblioteca = biblioteca;
        this.usuarioLogado = usuarioLogado;
    }

    // Controle de acesso: so quem pode gerenciar o acervo altera livros
    private boolean temPermissao() {
        if (usuarioLogado.podeGerenciarAcervo()) {
            return true;
        } else {
            System.out.println("Acesso negado: seu perfil nao pode alterar o acervo.");
            return false;
        }
    }

    public void listarLivros() {
        ArrayList<Livro> livros = biblioteca.getLivros();
        System.out.println("\n===== LIVROS CADASTRADOS =====");
        if (livros.size() == 0) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        for (int i = 0; i < livros.size(); i++) {
            livros.get(i).mostrarResumo();
        }
    }

    public void pesquisarLivros() {
        System.out.println("\n===== PESQUISAR LIVROS =====");
        String texto = Entrada.lerTexto("Digite parte do titulo ou do autor: ");
        ArrayList<Livro> encontrados = biblioteca.pesquisarLivros(texto);
        if (encontrados.size() == 0) {
            System.out.println("Nenhum livro encontrado para \"" + texto + "\".");
            return;
        }
        System.out.println(encontrados.size() + " livro(s) encontrado(s):");
        for (int i = 0; i < encontrados.size(); i++) {
            encontrados.get(i).mostrarResumo();
        }
    }

    // Lista so os livros de uma categoria escolhida
    public void listarPorCategoria() {
        System.out.println("\n===== LIVROS POR CATEGORIA =====");
        ArrayList<Categoria> categorias = biblioteca.getCategorias();
        for (int i = 0; i < categorias.size(); i++) {
            categorias.get(i).mostrar();
        }
        int idCategoria = Entrada.lerInteiro("Digite o ID da categoria: ");
        Categoria categoria = biblioteca.buscarCategoriaPorId(idCategoria);
        if (categoria == null) {
            System.out.println("Categoria nao encontrada.");
            return;
        }
        int quantidade = 0;
        ArrayList<Livro> livros = biblioteca.getLivros();
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getCategoria().getId() == categoria.getId()) {
                livros.get(i).mostrarResumo();
                quantidade++;
            }
        }
        if (quantidade == 0) {
            System.out.println("Nao ha livros nessa categoria.");
        }
    }

    public void verDetalhes() {
        int id = Entrada.lerInteiro("Digite o ID do livro: ");
        Livro livro = biblioteca.buscarLivroPorId(id);
        if (livro == null) {
            System.out.println("Livro nao encontrado.");
        } else {
            livro.mostrarDetalhes();
        }
    }

    public void cadastrarLivro() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== CADASTRAR LIVRO =====");

        // Regra de negocio: precisa existir pelo menos uma categoria
        if (biblioteca.getCategorias().size() == 0) {
            System.out.println("Cadastre uma categoria antes de cadastrar livros.");
            return;
        }

        String titulo = Entrada.lerTexto("Titulo: ");
        String autor = Entrada.lerTexto("Autor: ");

        // Regra de negocio: o ISBN nao pode se repetir
        String isbn = Entrada.lerTexto("ISBN: ");
        while (biblioteca.buscarLivroPorIsbn(isbn) != null) {
            System.out.println("Ja existe um livro com esse ISBN.");
            isbn = Entrada.lerTexto("ISBN: ");
        }

        int ano = Entrada.lerInteiroEntre("Ano de publicacao (1000 a 2026): ", 1000, 2026);
        String sinopse = Entrada.lerTexto("Sinopse: ");
        Categoria categoria = escolherCategoria();

        Livro livro = new Livro(biblioteca.gerarIdLivro(), titulo, autor, isbn, ano, sinopse, categoria);
        biblioteca.getLivros().add(livro);
        System.out.println("Livro cadastrado com sucesso! ID: " + livro.getId());
    }

    public void alterarLivro() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== ALTERAR LIVRO =====");
        listarLivros();
        int id = Entrada.lerInteiro("Digite o ID do livro que deseja alterar: ");
        Livro livro = biblioteca.buscarLivroPorId(id);
        if (livro == null) {
            System.out.println("Livro nao encontrado.");
            return;
        }

        System.out.println("Deixe em branco (Enter) para manter o valor atual.");

        String titulo = Entrada.lerTextoOpcional("Titulo [" + livro.getTitulo() + "]: ");
        if (!titulo.equals("")) {
            livro.setTitulo(titulo);
        }

        String autor = Entrada.lerTextoOpcional("Autor [" + livro.getAutor() + "]: ");
        if (!autor.equals("")) {
            livro.setAutor(autor);
        }

        String isbn = Entrada.lerTextoOpcional("ISBN [" + livro.getIsbn() + "]: ");
        if (!isbn.equals("")) {
            Livro outro = biblioteca.buscarLivroPorIsbn(isbn);
            // Pode usar o ISBN se ninguem tem ele, ou se o dono e o proprio livro
            if (outro == null || outro.getId() == livro.getId()) {
                livro.setIsbn(isbn);
            } else {
                System.out.println("Esse ISBN ja pertence a outro livro. ISBN mantido.");
            }
        }

        String ano = Entrada.lerTextoOpcional("Ano [" + livro.getAnoPublicacao() + "]: ");
        if (!ano.equals("")) {
            try {
                int novoAno = Integer.parseInt(ano);
                if (novoAno >= 1000 && novoAno <= 2026) {
                    livro.setAnoPublicacao(novoAno);
                } else {
                    System.out.println("Ano fora do intervalo 1000-2026. Ano mantido.");
                }
            } catch (NumberFormatException erro) {
                System.out.println("Ano invalido. Ano mantido.");
            }
        }

        String sinopse = Entrada.lerTextoOpcional("Sinopse (Enter para manter): ");
        if (!sinopse.equals("")) {
            livro.setSinopse(sinopse);
        }

        if (Entrada.confirmar("Deseja trocar a categoria?")) {
            livro.setCategoria(escolherCategoria());
        }

        System.out.println("Livro alterado com sucesso!");
    }

    public void excluirLivro() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== EXCLUIR LIVRO =====");
        listarLivros();
        int id = Entrada.lerInteiro("Digite o ID do livro que deseja excluir: ");
        Livro livro = biblioteca.buscarLivroPorId(id);
        if (livro == null) {
            System.out.println("Livro nao encontrado.");
            return;
        }
        if (Entrada.confirmar("Confirma a exclusao de \"" + livro.getTitulo() + "\"?")) {
            biblioteca.removerLivro(livro);
            System.out.println("Livro excluido com sucesso!");
        } else {
            System.out.println("Exclusao cancelada.");
        }
    }

    // Mostra as categorias e pede para o usuario escolher uma pelo ID
    private Categoria escolherCategoria() {
        ArrayList<Categoria> categorias = biblioteca.getCategorias();
        System.out.println("Categorias disponiveis:");
        for (int i = 0; i < categorias.size(); i++) {
            categorias.get(i).mostrar();
        }
        Categoria escolhida = null;
        while (escolhida == null) {
            int id = Entrada.lerInteiro("Digite o ID da categoria: ");
            escolhida = biblioteca.buscarCategoriaPorId(id);
            if (escolhida == null) {
                System.out.println("Categoria nao encontrada.");
            }
        }
        return escolhida;
    }
}
