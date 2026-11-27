package biblioteca;

// Perfil intermediario: cuida do acervo (livros e categorias),
// mas NAO gerencia usuarios.
public class Bibliotecario extends Usuario {

    public Bibliotecario(int id, String nome, String email, String senha) {
        super(id, nome, email, senha);
    }

    public String getPerfil() {
        return "Bibliotecario";
    }

    public boolean podeGerenciarAcervo() {
        return true;
    }
}
