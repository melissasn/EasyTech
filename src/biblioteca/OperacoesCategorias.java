package biblioteca;

import java.util.ArrayList;

// Operacoes com categorias (so Administrador e Bibliotecario usam).
public class OperacoesCategorias {

    private Biblioteca biblioteca;
    private Usuario usuarioLogado;

    public OperacoesCategorias(Biblioteca biblioteca, Usuario usuarioLogado) {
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

    public void listarCategorias() {
        ArrayList<Categoria> categorias = biblioteca.getCategorias();
        System.out.println("\n===== CATEGORIAS =====");
        if (categorias.size() == 0) {
            System.out.println("Nenhuma categoria cadastrada.");
            return;
        }
        for (int i = 0; i < categorias.size(); i++) {
            Categoria categoria = categorias.get(i);
            int quantidade = biblioteca.contarLivrosDaCategoria(categoria);
            System.out.println("[" + categoria.getId() + "] " + categoria.getNome()
                    + " (" + quantidade + " livro(s))");
        }
    }

    public void cadastrarCategoria() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== CADASTRAR CATEGORIA =====");
        String nome = Entrada.lerTexto("Nome da categoria: ");

        // Regra de negocio: nome de categoria nao pode se repetir
        if (biblioteca.buscarCategoriaPorNome(nome) != null) {
            System.out.println("Ja existe uma categoria com esse nome.");
            return;
        }

        Categoria categoria = new Categoria(biblioteca.gerarIdCategoria(), nome);
        biblioteca.getCategorias().add(categoria);
        System.out.println("Categoria cadastrada com sucesso!");
    }

    public void alterarCategoria() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== ALTERAR CATEGORIA =====");
        listarCategorias();
        int id = Entrada.lerInteiro("Digite o ID da categoria: ");
        Categoria categoria = biblioteca.buscarCategoriaPorId(id);
        if (categoria == null) {
            System.out.println("Categoria nao encontrada.");
            return;
        }

        String novoNome = Entrada.lerTexto("Novo nome: ");
        Categoria outra = biblioteca.buscarCategoriaPorNome(novoNome);
        if (outra != null && outra.getId() != categoria.getId()) {
            System.out.println("Ja existe outra categoria com esse nome.");
            return;
        }
        categoria.setNome(novoNome);
        System.out.println("Categoria alterada com sucesso!");
    }

    public void excluirCategoria() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== EXCLUIR CATEGORIA =====");
        listarCategorias();
        int id = Entrada.lerInteiro("Digite o ID da categoria: ");
        Categoria categoria = biblioteca.buscarCategoriaPorId(id);
        if (categoria == null) {
            System.out.println("Categoria nao encontrada.");
            return;
        }

        // Regra de negocio: nao pode excluir categoria que ainda tem livros
        int quantidade = biblioteca.contarLivrosDaCategoria(categoria);
        if (quantidade > 0) {
            System.out.println("Nao e possivel excluir: existem " + quantidade
                    + " livro(s) nessa categoria.");
            return;
        }

        if (Entrada.confirmar("Confirma a exclusao de \"" + categoria.getNome() + "\"?")) {
            biblioteca.getCategorias().remove(categoria);
            System.out.println("Categoria excluida com sucesso!");
        } else {
            System.out.println("Exclusao cancelada.");
        }
    }
}
