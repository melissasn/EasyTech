package biblioteca;

// Controla o fluxo principal: menu inicial, login, cadastro de leitor
// e escolha do menu de acordo com o perfil do usuario.
public class Sistema {

    private Biblioteca biblioteca;

    public Sistema() {
        this.biblioteca = new Biblioteca();
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n===== BIBLIOTECA DIGITAL =====");
            System.out.println("1 - Entrar");
            System.out.println("2 - Cadastrar-se como leitor");
            System.out.println("0 - Sair do sistema");
            opcao = Entrada.lerInteiroEntre("Escolha uma opcao: ", 0, 2);

            if (opcao == 1) {
                fazerLogin();
            } else if (opcao == 2) {
                cadastrarLeitor();
            } else {
                System.out.println("Ate logo!");
            }
        } while (opcao != 0);
    }

    // O usuario tem 3 tentativas para acertar e-mail e senha
    private void fazerLogin() {
        System.out.println("\n===== LOGIN =====");
        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            String email = Entrada.lerTexto("E-mail: ");
            String senha = Entrada.lerTexto("Senha: ");

            Usuario usuario = biblioteca.buscarUsuarioPorEmail(email);

            if (usuario == null) {
                System.out.println("E-mail ou senha incorretos. Tentativa " + tentativa + " de 3.");
            } else if (!usuario.senhaCorreta(senha)) {
                System.out.println("E-mail ou senha incorretos. Tentativa " + tentativa + " de 3.");
            } else if (!usuario.isAtivo()) {
                System.out.println("Este usuario esta desativado. Procure um administrador.");
                return;
            } else {
                System.out.println("Bem-vindo(a), " + usuario.getNome() + "! Perfil: " + usuario.getPerfil());
                abrirMenuDoPerfil(usuario);
                return;
            }
        }
        System.out.println("Numero maximo de tentativas atingido.");
    }

    // Cada perfil cai em um menu diferente
    private void abrirMenuDoPerfil(Usuario usuario) {
        String perfil = usuario.getPerfil();

        if (perfil.equals("Administrador")) {
            MenuAdministrador menu = new MenuAdministrador(biblioteca, usuario);
            menu.exibir();
        } else if (perfil.equals("Bibliotecario")) {
            MenuBibliotecario menu = new MenuBibliotecario(biblioteca, usuario);
            menu.exibir();
        } else if (perfil.equals("Leitor")) {
            // O objeto e um Usuario, mas aqui sabemos que e um Leitor (conversao de tipo)
            Leitor leitor = (Leitor) usuario;
            MenuLeitor menu = new MenuLeitor(biblioteca, leitor);
            menu.exibir();
        } else {
            System.out.println("Perfil desconhecido.");
        }
    }

    // Qualquer pessoa pode se cadastrar, mas SEMPRE como Leitor
    // (assim ninguem consegue criar um Administrador sozinho)
    private void cadastrarLeitor() {
        System.out.println("\n===== CADASTRO DE LEITOR =====");
        String nome = Entrada.lerTexto("Nome: ");

        String email = Entrada.lerEmail("E-mail: ");
        while (biblioteca.buscarUsuarioPorEmail(email) != null) {
            System.out.println("Ja existe um usuario com esse e-mail.");
            email = Entrada.lerEmail("E-mail: ");
        }

        String senha = Entrada.lerSenhaNova("Senha (minimo 6 caracteres): ");

        Leitor leitor = new Leitor(biblioteca.gerarIdUsuario(), nome, email, senha);
        biblioteca.getUsuarios().add(leitor);
        System.out.println("Cadastro realizado! Agora voce ja pode entrar.");
    }
}
