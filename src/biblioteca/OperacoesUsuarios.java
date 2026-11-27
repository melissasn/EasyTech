package biblioteca;

import java.util.ArrayList;

// Operacoes com usuarios. SO o Administrador tem permissao para usar.
public class OperacoesUsuarios {

    private Biblioteca biblioteca;
    private Usuario usuarioLogado;

    public OperacoesUsuarios(Biblioteca biblioteca, Usuario usuarioLogado) {
        this.biblioteca = biblioteca;
        this.usuarioLogado = usuarioLogado;
    }

    // Controle de acesso: confere a permissao do perfil antes de cada operacao
    private boolean temPermissao() {
        if (usuarioLogado.podeGerenciarUsuarios()) {
            return true;
        } else {
            System.out.println("Acesso negado: seu perfil nao pode gerenciar usuarios.");
            return false;
        }
    }

    public void listarUsuarios() {
        if (!temPermissao()) {
            return;
        }
        ArrayList<Usuario> usuarios = biblioteca.getUsuarios();
        System.out.println("\n===== USUARIOS =====");
        for (int i = 0; i < usuarios.size(); i++) {
            usuarios.get(i).mostrar();
        }
    }

    public void cadastrarUsuario() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== CADASTRAR USUARIO =====");
        String nome = Entrada.lerTexto("Nome: ");

        String email = Entrada.lerEmail("E-mail: ");
        while (biblioteca.buscarUsuarioPorEmail(email) != null) {
            System.out.println("Ja existe um usuario com esse e-mail.");
            email = Entrada.lerEmail("E-mail: ");
        }

        String senha = Entrada.lerSenhaNova("Senha (minimo 6 caracteres): ");

        System.out.println("Perfil: 1 - Administrador | 2 - Bibliotecario | 3 - Leitor");
        int perfil = Entrada.lerInteiroEntre("Escolha o perfil: ", 1, 3);

        int id = biblioteca.gerarIdUsuario();
        Usuario novo;
        if (perfil == 1) {
            novo = new Administrador(id, nome, email, senha);
        } else if (perfil == 2) {
            novo = new Bibliotecario(id, nome, email, senha);
        } else {
            novo = new Leitor(id, nome, email, senha);
        }
        biblioteca.getUsuarios().add(novo);
        System.out.println("Usuario cadastrado com sucesso como " + novo.getPerfil() + "!");
    }

    public void alterarUsuario() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== ALTERAR USUARIO =====");
        listarUsuarios();
        int id = Entrada.lerInteiro("Digite o ID do usuario: ");
        Usuario usuario = biblioteca.buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Usuario nao encontrado.");
            return;
        }

        System.out.println("Deixe em branco (Enter) para manter o valor atual.");

        String nome = Entrada.lerTextoOpcional("Nome [" + usuario.getNome() + "]: ");
        if (!nome.equals("")) {
            usuario.setNome(nome);
        }

        String email = Entrada.lerTextoOpcional("E-mail [" + usuario.getEmail() + "]: ");
        if (!email.equals("")) {
            Usuario outro = biblioteca.buscarUsuarioPorEmail(email);
            if (!Entrada.emailValido(email)) {
                System.out.println("E-mail invalido. E-mail mantido.");
            } else if (outro != null && outro.getId() != usuario.getId()) {
                System.out.println("Esse e-mail ja esta em uso. E-mail mantido.");
            } else {
                usuario.setEmail(email);
            }
        }

        String senha = Entrada.lerTextoOpcional("Nova senha (minimo 6 caracteres): ");
        if (!senha.equals("")) {
            if (senha.length() >= 6) {
                usuario.setSenha(senha);
            } else {
                System.out.println("Senha muito curta. Senha mantida.");
            }
        }

        System.out.println("Usuario alterado com sucesso!");
    }

    // Desativar = o usuario continua cadastrado, mas nao consegue mais entrar
    public void alterarSituacao() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== ATIVAR / DESATIVAR USUARIO =====");
        listarUsuarios();
        int id = Entrada.lerInteiro("Digite o ID do usuario: ");
        Usuario usuario = biblioteca.buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Usuario nao encontrado.");
            return;
        }

        if (usuario.isAtivo()) {
            // Vai desativar: confere as regras
            if (usuario.getId() == usuarioLogado.getId()) {
                System.out.println("Voce nao pode desativar a si mesmo.");
                return;
            }
            if (usuario.getPerfil().equals("Administrador") && biblioteca.contarAdministradoresAtivos() <= 1) {
                System.out.println("Nao e possivel desativar o ultimo administrador ativo.");
                return;
            }
            usuario.setAtivo(false);
            System.out.println("Usuario desativado.");
        } else {
            usuario.setAtivo(true);
            System.out.println("Usuario reativado.");
        }
    }

    public void excluirUsuario() {
        if (!temPermissao()) {
            return;
        }
        System.out.println("\n===== EXCLUIR USUARIO =====");
        listarUsuarios();
        int id = Entrada.lerInteiro("Digite o ID do usuario: ");
        Usuario usuario = biblioteca.buscarUsuarioPorId(id);
        if (usuario == null) {
            System.out.println("Usuario nao encontrado.");
            return;
        }
        if (usuario.getId() == usuarioLogado.getId()) {
            System.out.println("Voce nao pode excluir a si mesmo.");
            return;
        }
        if (usuario.getPerfil().equals("Administrador") && usuario.isAtivo()
                && biblioteca.contarAdministradoresAtivos() <= 1) {
            System.out.println("Nao e possivel excluir o ultimo administrador ativo.");
            return;
        }
        if (Entrada.confirmar("Confirma a exclusao de \"" + usuario.getNome() + "\"?")) {
            biblioteca.getUsuarios().remove(usuario);
            System.out.println("Usuario excluido com sucesso!");
        } else {
            System.out.println("Exclusao cancelada.");
        }
    }

    // Pequeno relatorio: conta quantos usuarios existem de cada perfil
    public void mostrarRelatorio() {
        if (!temPermissao()) {
            return;
        }
        int administradores = 0;
        int bibliotecarios = 0;
        int leitores = 0;
        ArrayList<Usuario> usuarios = biblioteca.getUsuarios();
        for (int i = 0; i < usuarios.size(); i++) {
            String perfil = usuarios.get(i).getPerfil();
            switch (perfil) {
                case "Administrador":
                    administradores++;
                    break;
                case "Bibliotecario":
                    bibliotecarios++;
                    break;
                default:
                    leitores++;
                    break;
            }
        }
        System.out.println("\n===== RELATORIO =====");
        System.out.println("Administradores: " + administradores);
        System.out.println("Bibliotecarios: " + bibliotecarios);
        System.out.println("Leitores: " + leitores);
        System.out.println("Livros: " + biblioteca.getLivros().size());
        System.out.println("Categorias: " + biblioteca.getCategorias().size());
    }
}
