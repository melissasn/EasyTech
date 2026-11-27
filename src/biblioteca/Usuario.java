package biblioteca;

// Classe abstrata: serve de base para os tres perfis (heranca).
// Nao existe "new Usuario()", so new Administrador(), new Bibliotecario() ou new Leitor().
public abstract class Usuario {

    // Atributos privados (encapsulamento)
    private int id;
    private String nome;
    private String email;
    private String senha;
    private boolean ativo;

    // Construtor
    public Usuario(int id, String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.ativo = true;
    }

    // Metodo abstrato: cada perfil escreve o seu proprio nome (polimorfismo)
    public abstract String getPerfil();

    // Permissoes: por padrao o usuario NAO pode nada.
    // As classes filhas sobrescrevem (polimorfismo) quando o perfil tiver a permissao.
    public boolean podeGerenciarUsuarios() {
        return false;
    }

    public boolean podeGerenciarAcervo() {
        return false;
    }

    public boolean podeFavoritar() {
        return false;
    }

    // Confere se a senha digitada e igual a senha do usuario
    public boolean senhaCorreta(String senhaDigitada) {
        if (senha.equals(senhaDigitada)) {
            return true;
        } else {
            return false;
        }
    }

    // Getters e setters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    // Mostra os dados do usuario na tela
    public void mostrar() {
        String situacao;
        if (ativo) {
            situacao = "Ativo";
        } else {
            situacao = "Desativado";
        }
        System.out.println("[" + id + "] " + nome + " | " + email + " | " + getPerfil() + " | " + situacao);
    }
}
