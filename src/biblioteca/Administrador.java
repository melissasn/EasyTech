package biblioteca;

// Perfil de maior privilegio: acesso completo ao sistema.
public class Administrador extends Usuario {

    public Administrador(int id, String nome, String email, String senha) {
        super(id, nome, email, senha);
    }

    public String getPerfil() {
        return "Administrador";
    }

    public boolean podeGerenciarUsuarios() {
        return true;
    }

    public boolean podeGerenciarAcervo() {
        return true;
    }
}
