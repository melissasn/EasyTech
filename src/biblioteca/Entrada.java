package biblioteca;

import java.util.Scanner;

// Classe auxiliar so para LER e VALIDAR o que o usuario digita.
// Os metodos sao static para podermos chamar assim: Entrada.lerTexto("Nome: ")
public class Entrada {

    private static Scanner teclado = new Scanner(System.in, "UTF-8");

    // Le um texto e repete ate o usuario digitar alguma coisa
    public static String lerTexto(String mensagem) {
        String texto = "";
        while (texto.equals("")) {
            System.out.print(mensagem);
            texto = teclado.nextLine().trim();
            if (texto.equals("")) {
                System.out.println("Campo obrigatorio. Tente novamente.");
            }
        }
        return texto;
    }

    // Le um texto que pode ficar em branco (usado na alteracao: Enter = manter)
    public static String lerTextoOpcional(String mensagem) {
        System.out.print(mensagem);
        return teclado.nextLine().trim();
    }

    // Le um numero inteiro e repete ate o usuario digitar um numero valido
    public static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = teclado.nextLine().trim();
            try {
                int numero = Integer.parseInt(texto);
                return numero;
            } catch (NumberFormatException erro) {
                System.out.println("Digite apenas numeros inteiros.");
            }
        }
    }

    // Le um numero que precisa estar entre minimo e maximo
    public static int lerInteiroEntre(String mensagem, int minimo, int maximo) {
        int numero = lerInteiro(mensagem);
        while (numero < minimo || numero > maximo) {
            System.out.println("Valor invalido. Digite um numero entre " + minimo + " e " + maximo + ".");
            numero = lerInteiro(mensagem);
        }
        return numero;
    }

    // Le um e-mail e confere se tem formato minimo (tem @ e tem . depois do @)
    public static String lerEmail(String mensagem) {
        String email = lerTexto(mensagem);
        while (!emailValido(email)) {
            System.out.println("E-mail invalido. Exemplo: nome@email.com");
            email = lerTexto(mensagem);
        }
        return email;
    }

    public static boolean emailValido(String email) {
        int posicaoArroba = email.indexOf("@");
        int posicaoPonto = email.lastIndexOf(".");
        if (posicaoArroba <= 0) {
            return false;
        }
        if (posicaoPonto < posicaoArroba + 2) {
            return false;
        }
        if (posicaoPonto == email.length() - 1) {
            return false;
        }
        if (email.contains(" ")) {
            return false;
        }
        return true;
    }

    // Le uma senha com no minimo 6 caracteres
    public static String lerSenhaNova(String mensagem) {
        String senha = lerTexto(mensagem);
        while (senha.length() < 6) {
            System.out.println("A senha deve ter no minimo 6 caracteres.");
            senha = lerTexto(mensagem);
        }
        return senha;
    }

    // Pergunta S/N e devolve true se for S
    public static boolean confirmar(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem + " (S/N): ");
            if (resposta.equalsIgnoreCase("S")) {
                return true;
            } else if (resposta.equalsIgnoreCase("N")) {
                return false;
            } else {
                System.out.println("Responda apenas S ou N.");
            }
        }
    }
}
